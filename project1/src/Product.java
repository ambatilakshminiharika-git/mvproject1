public class Product {
    private int prodID;
    private String prodName;
    private float prodCost;

    public Product(int prodID, String prodName, float prodCost) {
        this.prodID = prodID;
        this.prodName = prodName;
        this.prodCost = prodCost;
    }

    // toString() function
    @Override
    public String toString() {
        return "Product{" +
                "prodID=" + prodID +
                ", prodName='" + prodName + '\'' +
                ", prodCost=" + prodCost +
                '}';
    }

    public int getProdID() {
        return prodID;
    }

    public void setProdID(int prodID) {
        this.prodID = prodID;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public float getProdCost() {
        return prodCost;
    }

    public void setProdCost(float prodCost) {
        this.prodCost = prodCost;
    }
}
