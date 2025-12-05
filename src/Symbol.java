public enum Symbol{
    SEVEN("seven.png"),
    CHERRY("cherry.png"),
    BAR("bar.png"),
    BELL("bell.png");

    private final String imagePath;

    Symbol(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getImagePath() {
        return imagePath;
    }
}