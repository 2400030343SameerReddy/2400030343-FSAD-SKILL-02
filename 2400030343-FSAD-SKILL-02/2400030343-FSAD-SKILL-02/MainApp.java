public class MainApp {

    public static void main(String[] args){

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product("Laptop","Dell laptop",60000,5);
        Product p2 = new Product("Mouse","Wireless Mouse",500,20);

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        Product p = dao.getProduct(1);
        System.out.println("Product Name: "+p.getName());

        p.setPrice(65000);
        dao.updateProduct(p);

        dao.deleteProduct(2);

        System.out.println("CRUD operations completed");
    }
}