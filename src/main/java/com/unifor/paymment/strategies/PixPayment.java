package com.unifor.paymment.strategies;

import com.unifor.paymment.exceptions.PaymentException;
import com.unifor.paymment.interfaces.PaymentStrategy;

public class PixPayment implements PaymentStrategy {
    private String pixKey;
    private String beneficieary;

    public PixPayment(String pixKey, String beneficieary){
        this.beneficieary = beneficieary;
        this.pixKey = pixKey;
    }

    @Override
    public void pay(double amount) throws PaymentException {
        if((pixKey == null) || pixKey.isEmpty()){
            throw new PaymentException("Chave pix inválida");

        }

        System.out.println("Pagamento de R$ " + amount + " realizado via pix " + pixKey + " para: " + beneficieary);

    }

    @Override
    public String getPaymentDetails() {
        return "Pix: Chave " + pixKey + "Beneficiário: " + beneficieary;
    }
}
