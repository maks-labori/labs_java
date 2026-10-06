import org.example.TransportCard;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TransportCardTest {
    @Test
    void defaultConstructorLeavesFieldsEmpty(){
        TransportCard empty = new TransportCard();
        assertNull(empty.getOwner());
        assertEquals(0,empty.getBalance());
        assertEquals(0,empty.getSpent());
        assertEquals(0,empty.getTrips());
    }
    @Test
    void constructorRejectsNegativeBalance(){
        TransportCard card = new TransportCard("Ivanov",-50);
        assertEquals(0,card.getBalance());
        assertEquals("Ivanov",card.getOwner());
    }
    @Test
    void topUpIgnoresNonPositiveAmount(){
        TransportCard card = new TransportCard("Ivanov",300);
        int old_balance = card.getBalance();
        card.topUp(0);
        card.topUp(-100);
        int new_balance = card.getBalance();
        assertEquals(old_balance,new_balance);
    }
    @Test
    void topUpAddsPositiveAmount(){
        TransportCard card = new TransportCard("Ivanov",300);
        card.topUp(200);
        assertEquals(500,card.getBalance());
    }
    @Test
    void isPremiumIsTrueExactlyAt500(){
        TransportCard card1 = new TransportCard("Ivanov",500);
        assertTrue(card1.isPremium());
        TransportCard card2 = new TransportCard("Petrov",499);
        assertFalse(card2.isPremium());
    }
    @Test
    void payReducesBalanceAndCountsTrip(){
        TransportCard card = new TransportCard("Ivanov",500);
        assertTrue(card.pay(35));
        assertEquals(465,card.getBalance());
        assertEquals(1,card.getTrips());
        assertEquals(35,card.getSpent());
    }
    @Test
    void payRejectsAmountGreaterThanBalance(){
        TransportCard card = new TransportCard("Ivanov",100);
        assertFalse(card.pay(1000));
        assertEquals(100,card.getBalance());
        assertEquals(0,card.getTrips());
    }
    @Test
    void averageFareUsesIntegerDivision(){
        TransportCard card = new TransportCard("Ivanov",500);
        card.pay(35);
        card.pay(35);
        card.pay(40);
        assertEquals(36,card.getAverageFare());
    }
    @Test
    void averageFareIsZeroWithoutTrips(){
        TransportCard card = new TransportCard("Ivanov",500);
        assertEquals(0,card.getAverageFare());
    }
    @Test
    void copyConstructorMakesIndependentCopy(){
        TransportCard a = new TransportCard("Ivanov",300);
        TransportCard b = new TransportCard(a);
        assertEquals(a.getOwner(),b.getOwner());
        assertEquals(a.getBalance(),b.getBalance());
        assertEquals(a.getTrips(),b.getTrips());
        assertEquals(a.getSpent(),b.getSpent());
        b.topUp(200);
        assertEquals(300,a.getBalance());
        assertEquals(500,b.getBalance());
    }
    @Test
    void transferBetweenDifferentCards(){
        TransportCard a = new TransportCard("Ivanov",300);
        TransportCard b = new TransportCard("Petrov",100);
        assertTrue(a.TransferTo(b,200));
        assertEquals(100,a.getBalance());
        assertEquals(300,b.getBalance());
    }
    @Test
    void transferFailsWhenBalanceIsInsufficient(){
        TransportCard a = new TransportCard("Ivanov",199);
        TransportCard b = new TransportCard("Petrov",100);
        assertFalse(a.TransferTo(b,200));
        assertEquals(199,a.getBalance());
        assertEquals(100,b.getBalance());
    }
    @Test
    void transferSendingToTheSameCard(){
        TransportCard a = new TransportCard("Ivanov",200);
        assertFalse(a.TransferTo(a,100));
        assertEquals(200,a.getBalance());
    }
}
