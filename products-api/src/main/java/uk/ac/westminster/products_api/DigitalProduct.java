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

    public double getFileSizeMB() {

        return fileSizeMB;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }

    public void setDigitalProductUrl(String digitalProductUrl) {
        downloadUrl = digitalProductUrl;
    }

    @Override
    public String getSummary(){
        return  "Download url included" + getDownloadUrl() ;
    }

    @Override
    public void applyDiscount(double rate) {

    }

    @Override
    public double getDiscountPrice() {
        return 0;
    }



}
