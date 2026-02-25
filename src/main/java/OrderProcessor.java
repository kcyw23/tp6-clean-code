public class OrderProcessor {

    public double proc(String[] items, int[] q, double[] p, String c, int type, boolean m) {
        double t = 0;
        // Calculate total
        for (int i = 0; i < items.length; i++) {
            if (q[i] > 0) {
                double st = q[i] * p[i];
                t = t + st;
                // Debug
                // System.out.println(items[i] + ": " + st);
            }
        }

        // Apply discount
        if (type == 1) {
            t = t * 0.95;
        } else if (type == 2) {
            t = t * 0.90;
        } else if (type == 3) {
            t = t * 0.85;
        }

        // Shipping
        if (m == true) {
            if (t < 50) {
                t = t + 10;
            } else if (t < 100) {
                t = t + 5;
            }
        }

        // Tax
        t = t * 1.20;

        // Print receipt
        System.out.println("=== RECEIPT ===");
        System.out.println("Customer: " + c);
        for (int i = 0; i < items.length; i++) {
            if (q[i] > 0) {
                System.out.println(items[i] + " x" + q[i] + " = " + (q[i] * p[i]));
            }
        }
        System.out.println("TOTAL: " + t);
        System.out.println("===============");

        return t;
    }
}