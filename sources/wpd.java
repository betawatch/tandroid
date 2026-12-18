// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wpd implements aqd {
    public static final Object c = new Object();
    public volatile xpd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static wpd b(xpd xpdVar) {
        if (xpdVar instanceof wpd) {
            return (wpd) xpdVar;
        }
        wpd wpdVar = new wpd();
        wpdVar.b = c;
        wpdVar.a = xpdVar;
        return wpdVar;
    }

    @Override // bqd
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
