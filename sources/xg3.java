// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xg3 implements sxb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sxb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (rb7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ffa.o(e);
                    return null;
                }
            case 1:
                return (ug3) obj;
            case 2:
                return (zg3) obj;
            case 3:
                return (fi3) obj;
            case 4:
                return (gh3) obj;
            default:
                return (qq9) obj;
        }
    }
}
