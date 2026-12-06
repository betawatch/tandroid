// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xr3 implements u39 {
    public static final Object c = new Object();
    public volatile u39 a;
    public volatile Object b;

    public static u39 a(u39 u39Var) {
        if (u39Var instanceof xr3) {
            return u39Var;
        }
        xr3 xr3Var = new xr3();
        xr3Var.b = c;
        xr3Var.a = u39Var;
        return xr3Var;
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
