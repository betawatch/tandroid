// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yr3 implements t49 {
    public static final Object c = new Object();
    public volatile t49 a;
    public volatile Object b;

    public static t49 a(t49 t49Var) {
        if (t49Var instanceof yr3) {
            return t49Var;
        }
        yr3 yr3Var = new yr3();
        yr3Var.b = c;
        yr3Var.a = t49Var;
        return yr3Var;
    }

    @Override // u49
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
