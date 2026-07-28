import json
import sys
from pypdf import PdfReader
from dotenv import load_dotenv
load_dotenv()

from groq import Groq
client = Groq()

def parse_resume(resume_text):
    system_prompt = """you are a resume parser. you willbe given a resume in text format and you will extract the following things from the text in a json format .the json format should be like this:
{
  "name": "",
  "email": "",
  "phone": "",
  "skills": [],
  "experience_years": 0,
  "education": ""
}
If a field isn't found, use empty string "" or empty list []. Do not add extra fields."""
    response = client.chat.completions.create(
        model="llama-3.3-70b-versatile",
        messages=[
            {"role": "system", "content": system_prompt},
            {"role": "user", "content": resume_text}
        ],
        response_format = {"type": "json_object"}
    )
    return json.loads(response.choices[0].message.content)


def load_resume_from_file(file_path):
    if file_path.endswith('.pdf'):
        reader = PdfReader(file_path)
        text = ""
        for page in reader.pages:
            text += page.extract_text()
        return text
    else:
        with open(file_path, 'r', encoding='utf-8') as f:
            return f.read()


def flag_missing_fields(missing_fields):
    """This actually runs in YOUR code, not the model."""
    print(f"⚠️  Missing fields detected: {', '.join(missing_fields)}")
    return f"Flagged: {missing_fields}"

tools = [{
    "type": "function",
    "function": {
        "name": "flag_missing_fields",
        "description": "This function flags missing fields in the resume parsing result.",
        "parameters": {
            "type": "object",
            "properties": {
                "missing_fields": {
                    "type": "array",
                    "items": {"type": "string"},
                    "description": "List of missing fields in the resume parsing result."
                }
            },
            "required": ["missing_fields"]
        }
    }
}]

def check_resume_quality(parsed_data):
    response = client.chat.completions.create(
        model="llama-3.3-70b-versatile",  
        messages=[
            {"role": "user", "content": f"Check the quality of this resume parsing result: {json.dumps(parsed_data)}. If any fields are missing, call the function flag_missing_fields with the list of missing fields."}
        ],
        tools=tools,
        tool_choice="auto",
    )
    message = response.choices[0].message
    if message.tool_calls:
        for call in message.tool_calls:
            args = json.loads(call.function.arguments)
            flag_missing_fields(args["missing_fields"])
    else:
        print("✅ Resume looks complete.")


def chat_with_resume(question, resume_text):
    stream = client.chat.completions.create(
        model="llama-3.1-8b-instant",
        messages=[
            {"role": "system", "content": f"Answer questions about this resume:\n{resume_text}"},
            {"role": "user", "content": question}
        ],
        stream=True
    )
    for chunk in stream:
        piece = chunk.choices[0].delta.content
        if piece:
            print(piece, end="", flush=True)
    print()  # newline after streaming finishes


if __name__ == "__main__":
    if len(sys.argv) < 2:
        print("Usage: python resume_parser.py <resume_file>")
        sys.exit(1)

    filepath = sys.argv[1]
    resume_text = load_resume_from_file(filepath)

    print("📄 Parsing resume...")
    result = parse_resume(resume_text)
    print(json.dumps(result, indent=2))

    print("\n🔍 Checking quality...")
    check_resume_quality(result)

    output_file = filepath.rsplit('.', 1)[0] + "_parsed.json"
    with open(output_file, 'w') as f:
        json.dump(result, f, indent=2)
    print(f"\n✅ Saved to {output_file}")

    print("\n💬 Ask a question about this resume (or press Enter to skip):")
    question = input("> ")
    if question:
        chat_with_resume(question, resume_text)