## 1. Database Schema

#### Customers

```sql
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    email VARCHAR(100),
    city VARCHAR(50),
    created_at DATE
);
```

#### Products

```sql
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2)
);
```

#### Orders

```sql
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    status VARCHAR(20),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);
```

#### Order Items

```sql
CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY,
    order_id INT,
    product_id INT,
    quantity INT,
    unit_price DECIMAL(10,2),
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);
```

#### Payments

```sql
CREATE TABLE payments (
    payment_id INT PRIMARY KEY,
    order_id INT,
    payment_date DATE,
    amount DECIMAL(10,2),
    payment_method VARCHAR(30),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);
```

---

#### List all customers from a specific city

```sql
```

#### Find all products priced above 500

```sql
```

#### Count total number of orders

```sql
```

---

#### Find total orders placed by each customer

```sql
```

#### Calculate total revenue per order

```sql
```

#### Find customers who never placed an order

```sql
```
---


#### Top 3 highest spending customers

```sql
```

#### Find monthly revenue

```sql

```

#### Customers who placed more than one order on the same day

```sql
```

---

#### Products that were never sold

```sql
```

---

#### Rank customers by total spending

```
```

#### Running total of daily revenue

```sql
```
#### Most popular product by quantity sold

```sql

```