// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xed implements bfd {
    public static final Object c = new Object();
    public volatile yed a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static xed b(yed yedVar) {
        if (yedVar instanceof xed) {
            return (xed) yedVar;
        }
        xed xedVar = new xed();
        xedVar.b = c;
        xedVar.a = yedVar;
        return xedVar;
    }

    @Override // cfd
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
