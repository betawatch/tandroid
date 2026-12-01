// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xq3 implements l19 {
    public static final Object c = new Object();
    public volatile l19 a;
    public volatile Object b;

    public static l19 a(l19 l19Var) {
        if (l19Var instanceof xq3) {
            return l19Var;
        }
        xq3 xq3Var = new xq3();
        xq3Var.b = c;
        xq3Var.a = l19Var;
        return xq3Var;
    }

    @Override // m19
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
