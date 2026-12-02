// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xq3 implements n19 {
    public static final Object c = new Object();
    public volatile n19 a;
    public volatile Object b;

    public static n19 a(n19 n19Var) {
        if (n19Var instanceof xq3) {
            return n19Var;
        }
        xq3 xq3Var = new xq3();
        xq3Var.b = c;
        xq3Var.a = n19Var;
        return xq3Var;
    }

    @Override // n19
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
