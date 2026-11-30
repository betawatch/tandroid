// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w8d implements a9d {
    public static final Object c = new Object();
    public volatile x8d a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static w8d b(x8d x8dVar) {
        if (x8dVar instanceof w8d) {
            return (w8d) x8dVar;
        }
        w8d w8dVar = new w8d();
        w8dVar.b = c;
        w8dVar.a = x8dVar;
        return w8dVar;
    }

    @Override // b9d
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
