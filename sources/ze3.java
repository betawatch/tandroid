// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ze3 implements ypb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ypb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (g77) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    xha.p(e);
                    return null;
                }
            case 1:
                return (we3) obj;
            case 2:
                return (bf3) obj;
            case 3:
                return (hg3) obj;
            case 4:
                return (if3) obj;
            default:
                return (pk9) obj;
        }
    }
}
