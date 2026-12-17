// thanks to BroCode on yt for the tutorials

public class Generics {
    public static void main(String[] args)
    {
        Product<String, Double> product1 = new Product<>("banana",5.80);
        Product<String, Integer> product2 = new Product<>("ticket",15);

        System.out.println(product2.getItem());
        System.out.println(product2.getPrice());
    }
}

// Generics = A concept where you can write a class, interface, or method
//                     that is compatible with different data types.
//                     type parameter (placeholder that gets replaced with a real type)
//                     type argument (specifies the type)
