// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class z9d implements dad {
    public static final Object c = new Object();
    public volatile aad a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static z9d b(aad aadVar) {
        if (aadVar instanceof z9d) {
            return (z9d) aadVar;
        }
        z9d z9dVar = new z9d();
        z9dVar.b = c;
        z9dVar.a = aadVar;
        return z9dVar;
    }

    @Override // ead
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
