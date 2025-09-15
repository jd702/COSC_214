package Calculations;
public class CreditCard {
    private String cardNumber;
    private String cardHolderName;
    private String expirationDate;
    private String cvv;

    public CreditCard(String cardNumber, String cardHolderName, String expirationDate, String cvv) {

        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
        }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;

    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public String getCvv() {
        return cvv;
    }

    public class CreditCardTest {
        public static void main(String[] args) {
            
            //create a credit card obj
            CreditCard myCard = new CreditCard(
                "1234 5678 9812 3456",
                "Jane Donovan",
                "12/12",
                "124"
            );

            //print results from credit cardobj
            System.out.println("Card Number: " + myCard.getCardNumber());
            System.out.println("Card Holder: " + myCard.getCardHolderName());
            System.out.println("Expiration" + myCard.getExpirationDate());
            System.out.println("CVV: " + myCard.getCvv());
            
        }
    }
}