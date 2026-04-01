class CartExecutor {
    public static void main(String[] args) {
        
Cart cart1 = new Cart();
cart1.cartId = 1;
cart1.customerName = "Aarav sharma";
cart1.totalItems = 2;
cart1.totalAmount = 399.0;
cart1.paymentMethod = "UPI";

Order ord1 = new Order();
ord1.orderId = 1401;
ord1.productName = "wireless headphones";
ord1.orderStatus = "Processing";
ord1.deliveryDate = "2025-02-02";
ord1.address = "BTM Layout";

cart1.order = ord1;
cart1.getCartDetails();


Cart cart2 = new Cart();
cart2.cartId = 2;
cart2.customerName = "Vivaan reddy";
cart2.totalItems = 3;
cart2.totalAmount = 499.0;
cart2.paymentMethod = "Credit Card";

Order ord2 = new Order();
ord2.orderId = 1402;
ord2.productName = "smartphone";
ord2.orderStatus = "Shipped";
ord2.deliveryDate = "2025-03-03";
ord2.address = "whitefield";

cart2.order = ord2;
cart2.getCartDetails();


Cart cart3 = new Cart();
cart3.cartId = 3;
cart3.customerName = "Adithya ";
cart3.totalItems = 4;
cart3.totalAmount = 599.0;
cart3.paymentMethod = "Debit Card";

Order ord3 = new Order();
ord3.orderId = 1403;
ord3.productName = "laptop";
ord3.orderStatus = "Delivered";
ord3.deliveryDate = "2025-04-04";
ord3.address = "Indiranagar";

cart3.order = ord3;
cart3.getCartDetails();


Cart cart4 = new Cart();
cart4.cartId = 4;
cart4.customerName = "krishna";
cart4.totalItems = 5;
cart4.totalAmount = 699.0;
cart4.paymentMethod = "Net Banking";

Order ord4 = new Order();
ord4.orderId = 1404;
ord4.productName = "bluetooth";
ord4.orderStatus = "Cancelled";
ord4.deliveryDate = "2025-05-05";
ord4.address = "jayanagr";

cart4.order = ord4;
cart4.getCartDetails();


Cart cart5 = new Cart();
cart5.cartId = 5;
cart5.customerName = "arjun";
cart5.totalItems = 6;
cart5.totalAmount = 799.0;
cart5.paymentMethod = "COD";

Order ord5 = new Order();
ord5.orderId = 1405;
ord5.productName = "smart watch";
ord5.orderStatus = "Returned";
ord5.deliveryDate = "2025-06-06";
ord5.address = "yelahanka";

cart5.order = ord5;
cart5.getCartDetails();


Cart cart6 = new Cart();
cart6.cartId = 6;
cart6.customerName = "sai kiran";
cart6.totalItems = 7;
cart6.totalAmount = 899.0;
cart6.paymentMethod = "UPI";

Order ord6 = new Order();
ord6.orderId = 1406;
ord6.productName = "gaming mouse";
ord6.orderStatus = "Processing";
ord6.deliveryDate = "2025-07-07";
ord6.address = "electronic city";

cart6.order = ord6;
cart6.getCartDetails();


Cart cart7 = new Cart();
cart7.cartId = 7;
cart7.customerName = "Rohan readdy";
cart7.totalItems = 8;
cart7.totalAmount = 999.0;
cart7.paymentMethod = "Credit Card";

Order ord7 = new Order();
ord7.orderId = 1407;
ord7.productName = "mechanical keyboard";
ord7.orderStatus = "Shipped";
ord7.deliveryDate = "2025-08-08";
ord7.address = "marathalli";

cart7.order = ord7;
cart7.getCartDetails();


Cart cart8 = new Cart();
cart8.cartId = 8;
cart8.customerName = "yash";
cart8.totalItems = 9;
cart8.totalAmount = 1099.0;
cart8.paymentMethod = "Debit Card";

Order ord8 = new Order();
ord8.orderId = 1408;
ord8.productName = "led monitor";
ord8.orderStatus = "Delivered";
ord8.deliveryDate = "2025-09-09";
ord8.address = "rajajinagar";

cart8.order = ord8;
cart8.getCartDetails();


Cart cart9 = new Cart();
cart9.cartId = 9;
cart9.customerName = "dev sing";
cart9.totalItems = 10;
cart9.totalAmount = 1199.0;
cart9.paymentMethod = "Net Banking";

Order ord9 = new Order();
ord9.orderId = 1409;
ord9.productName = "tablet";
ord9.orderStatus = "Cancelled";
ord9.deliveryDate = "2025-10-10";
ord9.address = "malleshwarm";

cart9.order = ord9;
cart9.getCartDetails();


Cart cart10 = new Cart();
cart10.cartId = 10;
cart10.customerName = "Ishaan";
cart10.totalItems = 1;
cart10.totalAmount = 1299.0;
cart10.paymentMethod = "COD";

Order ord10 = new Order();
ord10.orderId = 1410;
ord10.productName = "Power bank";
ord10.orderStatus = "Returned";
ord10.deliveryDate = "2025-11-11";
ord10.address = "HSR layout";

cart10.order = ord10;
cart10.getCartDetails();

Cart cart1 = new Cart();
cart1.cartId = 1;
cart1.customerName = "manav";
cart1.totalItems = 2;
cart1.totalAmount = 399.0;
cart1.paymentMethod = "UPI";

Order ord1 = new Order();
ord1.orderId = 1401;
ord1.productName = "USB pendrive";
ord1.orderStatus = "Processing";
ord1.deliveryDate = "2025-02-02";
ord1.address = "Banashankari";

cart1.order = ord1;
cart1.getCartDetails();


Cart cart2 = new Cart();
cart2.cartId = 2;
cart2.customerName = "arya";
cart2.totalItems = 3;
cart2.totalAmount = 499.0;
cart2.paymentMethod = "Credit Card";

Order ord2 = new Order();
ord2.orderId = 1402;
ord2.productName = "External Hard disk";
ord2.orderStatus = "Shipped";
ord2.deliveryDate = "2025-03-03";
ord2.address = "KR puram";

cart2.order = ord2;
cart2.getCartDetails();


Cart cart3 = new Cart();
cart3.cartId = 3;
cart3.customerName = "kabir";
cart3.totalItems = 4;
cart3.totalAmount = 599.0;
cart3.paymentMethod = "Debit Card";

Order ord3 = new Order();
ord3.orderId = 1403;
ord3.productName = "Printer";
ord3.orderStatus = "Delivered";
ord3.deliveryDate = "2025-04-04";
ord3.address = "Hebbal";

cart3.order = ord3;
cart3.getCartDetails();


Cart cart4 = new Cart();
cart4.cartId = 4;
cart4.customerName = "rahul";
cart4.totalItems = 5;
cart4.totalAmount = 699.0;
cart4.paymentMethod = "Net Banking";

Order ord4 = new Order();
ord4.orderId = 1404;
ord4.productName = "Scanner";
ord4.orderStatus = "Cancelled";
ord4.deliveryDate = "2025-05-05";
ord4.address = "Keneri";

cart4.order = ord4;
cart4.getCartDetails();



Cart cart5 = new Cart();
cart5.cartId = 5;
cart5.customerName = "neel guptha";
cart5.totalItems = 6;
cart5.totalAmount = 799.0;
cart5.paymentMethod = "COD";

Order ord5 = new Order();
ord5.orderId = 1405;
ord5.productName = "wifi routor";
ord5.orderStatus = "Returned";
ord5.deliveryDate = "2025-06-06";
ord5.address = "magadi";

cart5.order = ord5;
cart5.getCartDetails();


Cart cart6 = new Cart();
cart6.cartId = 6;
cart6.customerName = "harsha";
cart6.totalItems = 7;
cart6.totalAmount = 899.0;
cart6.paymentMethod = "UPI";

Order ord6 = new Order();
ord6.orderId = 1406;
ord6.productName = "air conditioner";
ord6.orderStatus = "Processing";
ord6.deliveryDate = "2025-07-07";
ord6.address = "Kormagal";

cart6.order = ord6;
cart6.getCartDetails();

Cart cart7 = new Cart();
cart7.cartId = 7;
cart7.customerName = "siddharth rao";
cart7.totalItems = 8;
cart7.totalAmount = 999.0;
cart7.paymentMethod = "Credit Card";

Order ord7 = new Order();
ord7.orderId = 1407;
ord7.productName = "refigeretor";
ord7.orderStatus = "Shipped";
ord7.deliveryDate = "2025-08-08";
ord7.address = "Bellandur";

cart7.order = ord7;
cart7.getCartDetails();

Cart cart8 = new Cart();
cart8.cartId = 8;
cart8.customerName = "kunal sheety";
cart8.totalItems = 9;
cart8.totalAmount = 1099.0;
cart8.paymentMethod = "Debit Card";

Order ord8 = new Order();
ord8.orderId = 1408;
ord8.productName = "washing machine";
ord8.orderStatus = "Delivered";
ord8.deliveryDate = "2025-09-09";
ord8.address = "Sarijapur";

cart8.order = ord8;
cart8.getCartDetails();



Cart cart9 = new Cart();
cart9.cartId = 9;
cart9.customerName = "pranav ";
cart9.totalItems = 10;
cart9.totalAmount = 1199.0;
cart9.paymentMethod = "Net Banking";

Order ord9 = new Order();
ord9.orderId = 1409;
ord9.productName = "microwave oven";
ord9.orderStatus = "Cancelled";
ord9.deliveryDate = "2025-10-10";
ord9.address = "Ulsoor";

cart9.order = ord9;
cart9.getCartDetails();



Cart cart10 = new Cart();
cart10.cartId = 10;
cart10.customerName = "tejas";
cart10.totalItems = 1;
cart10.totalAmount = 1299.0;
cart10.paymentMethod = "COD";

Order ord10 = new Order();
ord10.orderId = 1410;
ord10.productName = "elctric kettale";
ord10.orderStatus = "Returned";
ord10.deliveryDate = "2025-11-11";
ord10.address = "Basavangudi";

cart10.order = ord10;
cart10.getCartDetails();


Cart cart21 = new Cart();
cart21.cartId = 21;
cart21.customerName = "varun";
cart21.totalItems = 2;
cart21.totalAmount = 2399.0;
cart21.paymentMethod = "UPI";

Order ord21 = new Order();
ord21.orderId = 1421;
ord21.productName = "induction stove";
ord21.orderStatus = "Processing";
ord21.deliveryDate = "2025-10-22";
ord21.address = "Rt nagr";

cart21.order = ord21;
cart21.getCartDetails();


Cart cart22 = new Cart();
cart22.cartId = 22;
cart22.customerName = "amit ";
cart22.totalItems = 3;
cart22.totalAmount = 2499.0;
cart22.paymentMethod = "Credit Card";

Order ord22 = new Order();
ord22.orderId = 1422;
ord22.productName = "digital camera";
ord22.orderStatus = "Shipped";
ord22.deliveryDate = "2025-11-23";
ord22.address = "domlur";

cart22.order = ord22;
cart22.getCartDetails();


Cart cart23 = new Cart();
cart23.cartId = 23;
cart23.customerName = "rithik";
cart23.totalItems = 4;
cart23.totalAmount = 2599.0;
cart23.paymentMethod = "Debit Card";

Order ord23 = new Order();
ord23.orderId = 1423;
ord23.productName = "mixer grinder";
ord23.orderStatus = "Delivered";
ord23.deliveryDate = "2025-12-24";
ord23.address = "nagawara";

cart23.order = ord23;
cart23.getCartDetails();


Cart cart24 = new Cart();
cart24.cartId = 24;
cart24.customerName = "shail";
cart24.totalItems = 5;
cart24.totalAmount = 2699.0;
cart24.paymentMethod = "Net Banking";

Order ord24 = new Order();
ord24.orderId = 1424;
ord24.productName = "celling fan";
ord24.orderStatus = "Cancelled";
ord24.deliveryDate = "2025-01-25";
ord24.address = "peenya";

cart24.order = ord24;
cart24.getCartDetails();


Cart cart25 = new Cart();
cart25.cartId = 25;
cart25.customerName = "nikhil";
cart25.totalItems = 6;
cart25.totalAmount = 2799.0;
cart25.paymentMethod = "COD";

Order ord25 = new Order();
ord25.orderId = 1425;
ord25.productName = "water purifier";
ord25.orderStatus = "Returned";
ord25.deliveryDate = "2025-02-26";
ord25.address = "yeshwantahpura";

cart25.order = ord25;
cart25.getCartDetails();


Cart cart26 = new Cart();
cart26.cartId = 26;
cart26.customerName = "Omkar";
cart26.totalItems = 7;
cart26.totalAmount = 2899.0;
cart26.paymentMethod = "UPI";

Order ord26 = new Order();
ord26.orderId = 1426;
ord26.productName = "vaccum cleaner";
ord26.orderStatus = "Processing";
ord26.deliveryDate = "2025-03-27";
ord26.address = "kalyannagar";

cart26.order = ord26;
cart26.getCartDetails();


Cart cart27 = new Cart();
cart27.cartId = 27;
cart27.customerName = "ankit";
cart27.totalItems = 8;
cart27.totalAmount = 2999.0;
cart27.paymentMethod = "Credit Card";

Order ord27 = new Order();
ord27.orderId = 1427;
ord27.productName = "tripod stand";
ord27.orderStatus = "Shipped";
ord27.deliveryDate = "2025-04-28";
ord27.address = "hennur";

cart27.order = ord27;
cart27.getCartDetails();


Cart cart28 = new Cart();
cart28.cartId = 28;
cart28.customerName = "darshan";
cart28.totalItems = 9;
cart28.totalAmount = 3099.0;
cart28.paymentMethod = "Debit Card";

Order ord28 = new Order();
ord28.orderId = 1428;
ord28.productName = "Fitness band";
ord28.orderStatus = "Delivered";
ord28.deliveryDate = "2025-05-01";
ord28.address = "vijayanagr";

cart28.order = ord28;
cart28.getCartDetails();


Cart cart29 = new Cart();
cart29.cartId = 29;
cart29.customerName = "puneet";
cart29.totalItems = 10;
cart29.totalAmount = 3199.0;
cart29.paymentMethod = "Net Banking";

Order ord29 = new Order();
ord29.orderId = 1429;
ord29.productName = "Vr headset";
ord29.orderStatus = "Cancelled";
ord29.deliveryDate = "2025-06-02";
ord29.address = "chandapura";

cart29.order = ord29;
cart29.getCartDetails();
    }
}
