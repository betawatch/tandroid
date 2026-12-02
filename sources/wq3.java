// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wq3 implements m19 {
    public static final Object c = new Object();
    public volatile m19 a;
    public volatile Object b;

    public static m19 a(m19 m19Var) {
        if (m19Var instanceof wq3) {
            return m19Var;
        }
        wq3 wq3Var = new wq3();
        wq3Var.b = c;
        wq3Var.a = m19Var;
        return wq3Var;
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
