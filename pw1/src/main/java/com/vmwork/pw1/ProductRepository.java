package com.vmwork.pw1;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class ProductRepository {
    private static final List<Product> products = new CopyOnWriteArrayList<>();
    private static final AtomicInteger counter = new AtomicInteger(0);

    static {
        addProduct(new Product(0, "iPhone 13 Pro", "Чудовий стан, 128ГБ, колір Sierra Blue.", 25000, "Електроніка", "https://images.unsplash.com/photo-1632661674596-df8be070a5c5?w=500", "Київ"));
        addProduct(new Product(0, "Велосипед Giant", "Гірський велосипед, 29 колеса, після ТО.", 15000, "Спорт", "https://images.unsplash.com/photo-1485965120184-e220f721d03e?w=500", "Львів"));
        addProduct(new Product(0, "Крісло офісне", "Ергономічне крісло, сітка, регулювання підлокітників.", 4500, "Дім і сад", "https://images.unsplash.com/photo-1505797149-43b007662973?w=500", "Одеса"));
        addProduct(new Product(0, "MacBook Air M1", "8/256, ідеальний стан, повний комплект.", 32000, "Електроніка", "https://images.unsplash.com/photo-1611186871348-b1ec696e52c9?w=500", "Київ"));
        addProduct(new Product(0, "Кросівки Nike Air Max", "Оригінал, нові, розмір 43.", 3800, "Мода", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500", "Дніпро"));
        addProduct(new Product(0, "Диван кутовий", "Великий диван, тканина антикіготь.", 12000, "Дім і сад", "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=500", "Харків"));
    }

    public static List<Product> getAll() {
        return new ArrayList<>(products);
    }

    public static void addProduct(Product product) {
        product.setId(counter.incrementAndGet());
        products.add(product);
    }

    public static Optional<Product> getById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }

    public static List<Product> search(String query) {
        if (query == null || query.isEmpty()) return getAll();
        String lowerQuery = query.toLowerCase();
        return products.stream()
                .filter(p -> p.getTitle().toLowerCase().contains(lowerQuery) || p.getDescription().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }
}
