// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yad implements cbd {
    public static final Object c = new Object();
    public volatile zad a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static yad b(zad zadVar) {
        if (zadVar instanceof yad) {
            return (yad) zadVar;
        }
        yad yadVar = new yad();
        yadVar.b = c;
        yadVar.a = zadVar;
        return yadVar;
    }

    @Override // dbd
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.a();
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
