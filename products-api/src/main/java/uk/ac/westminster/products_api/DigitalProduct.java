package uk.ac.westminster.products_api;

public class DigitalProduct extends Product implements Discountable {
    private String downloadUrl;
    private double fileSizeMB;

    public DigitalProduct(Long id,
                          String name,
                          Double price,
                          String downloadUrl,
                          Double fileSizeMB){
        super(id, name, price);
        this.fileSizeMB = fileSizeMB;
        this.downloadUrl = downloadUrl;
    }

    public double getDigitalProductSize() {

        return fileSizeMB;
    }

    public String getDigitalProductUrl() {

        return downloadUrl;
    }

    public void setDigitalProductSize(
            double digitalProductSize) {
        fileSizeMB = digitalProductSize;
    }

    public void setDigitalProductUrl(String digitalProductUrl) {
        downloadUrl = digitalProductUrl;
    }

    @Override
    public String getSummary(){
        return  "Download url included" + getDigitalProductUrl() ;
    }

    @Override
    public void applyDiscount(double rate) {

    }

    @Override
    public double getDiscountPrice() {
        return 0;
    }



}
