import tiktoken
from groq import Groq
from dotenv import load_dotenv
load_dotenv()
client = Groq()

# Define Pricing per 1,000,000 tokens
PRICING = {
    "llama-3.3-70b-versatile": {"input": 0.59, "output": 0.79},
    "llama-3.1-8b-instant":    {"input": 0.05, "output": 0.08},
}

def count_tokens(text, model='cl100k_base'):
    """Count tokens using tiktoken (OpenAI's tokenizer is a close approximation for Llama)."""
    encoding = tiktoken.get_encoding(model)
    tokens = encoding.encode(text)
    return len(tokens)

def estimate_cost(input_tokens, output_tokens, model):
    rate = PRICING.get(model, {"input": 0, "output": 0})
    input_cost = (input_tokens / 1_000_000) * rate["input"]
    output_cost = (output_tokens / 1_000_000) * rate["output"]
    return input_cost + output_cost

conversation = [] 

def add_message(role, content):
    conversation.append({"role": role, "content": content})

session_cost = 0.0

def stream_chat_turn(user_input, model="llama-3.3-70b-versatile"):
    global session_cost
    
    add_message("user", user_input)
    input_tokens = count_tokens(user_input)
    
    
    stream = client.chat.completions.create(
        model=model,
        messages=conversation,
        stream=True
    )

    full_response = ""
    for chunk in stream:
        
        piece = chunk.choices[0].delta.content
        if piece:
            print(piece, end="", flush=True)
            full_response += piece
            
    print() 

    add_message("assistant", full_response)
    
    output_tokens = count_tokens(full_response)
    turn_cost = estimate_cost(input_tokens, output_tokens, model)
    session_cost += turn_cost

    print(f"\n[tokens: {input_tokens} in / {output_tokens} out | this turn: ${turn_cost:.6f} | session total: ${session_cost:.6f}]")
    return full_response

if __name__ == "__main__":
    print("💬 Streaming chatbot with live cost tracking. Type 'exit' to quit.\n")
    
    while True:
        user_input = input("\nYou: ")
        if user_input.lower() == "exit":
            print(f"\nSession ended. Total estimated cost: ${session_cost:.6f}")
            break

        print("Bot: ", end="")
        stream_chat_turn(user_input)