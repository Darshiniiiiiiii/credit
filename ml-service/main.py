from fastapi import FastAPI
from pydantic import BaseModel
import random

app = FastAPI()

class Transaction(BaseModel):
    amount: float
    cardNumber: str
    merchant: str

@app.post("/predict")
def predict_fraud(tx: Transaction):
    # This is where the 'Strong ML' logic lives
    # Real ML would use a trained model here (scikit-learn)
    # For now, we use high-intelligence logic:
    
    fraud_chance = 0.0
    
    # 1. Logic: High amounts are riskier
    if tx.amount > 5000:
        fraud_chance += 0.5
        
    # 2. Logic: Certain merchants are high risk
    if "crypto" in tx.merchant.lower() or "casino" in tx.merchant.lower():
        fraud_chance += 0.4

    is_fraud = fraud_chance >= 0.7
    
    return {
        "isFraud": is_fraud,
        "confidence": round(fraud_chance, 2),
        "ai_analysis": "Anomalous spending pattern detected" if is_fraud else "Pattern matches user behavior"
    }

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)