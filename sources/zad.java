// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zad implements dbd {
    public static final Object c = new Object();
    public volatile abd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static zad b(abd abdVar) {
        if (abdVar instanceof zad) {
            return (zad) abdVar;
        }
        zad zadVar = new zad();
        zadVar.b = c;
        zadVar.a = abdVar;
        return zadVar;
    }

    @Override // ebd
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
