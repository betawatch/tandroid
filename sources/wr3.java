// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wr3 implements t39 {
    public static final Object c = new Object();
    public volatile t39 a;
    public volatile Object b;

    public static t39 a(t39 t39Var) {
        if (t39Var instanceof wr3) {
            return t39Var;
        }
        wr3 wr3Var = new wr3();
        wr3Var.b = c;
        wr3Var.a = t39Var;
        return wr3Var;
    }

    @Override // u39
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
