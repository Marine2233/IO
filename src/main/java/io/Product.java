package io;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class Product {
    public static void main(String[] args) {

        ArrayList<Product>products = new ArrayList<>(Arrays.asList(
                new Product(2000,1,"Block"),
                new Product(1800,1,"brash"),
                new Product(4500,1,"shoes")));

        ArrayList<Product>pars= new ArrayList<>();

        try(BufferedWriter writer = new BufferedWriter(new FileWriter("products.docks"));
            BufferedReader reader = new BufferedReader(new FileReader("products.docks"))) {

            for (Product product:products){
                writer.write(String.valueOf(product));
                writer.newLine();
            }
            writer.flush();

            String line;
            while ((line = reader.readLine())!= null) {
                String[] split = line.split(";");
                if (split.length == 3) {
                   Product product = new Product(Double.parseDouble(split[1].strip()),
                            Integer.parseInt(split[2].strip()),
                            split[0].strip());
                    pars.add(product);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        pars.forEach(Product::print);
    }


    private String name;
    private double cost;
    private int count;

    public Product(double cost, int count, String name) {
        this.cost = cost;
        this.count = count;
        this.name = name;
    }


    public double getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + ';' +cost + ";" + count +";";
    }

    public int getCount() {
        return count;
    }

    public void print(){
        System.out.println(name + "; цена: "+getCost()+"; кол-во: "+getCount());
    }
}
