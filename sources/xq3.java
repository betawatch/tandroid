// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xq3 implements jz8 {
    public static final Object c = new Object();
    public volatile jz8 a;
    public volatile Object b;

    public static jz8 a(jz8 jz8Var) {
        if (jz8Var instanceof xq3) {
            return jz8Var;
        }
        xq3 xq3Var = new xq3();
        xq3Var.b = c;
        xq3Var.a = jz8Var;
        return xq3Var;
    }

    @Override // jz8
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
