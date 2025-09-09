enum coin{
    TEN(10),
    FIVE(5),
    HUNDRED(100),
    TWOHUNDRED(200),
    FIVEHUNDRED(500),
    TWOTHOUSAND(2000);

    private final int coinValue;

    coin(int coinValue){
        this.coinValue = coinValue;
    }

    public int getCoinValue() {
        return coinValue;
    }
}
