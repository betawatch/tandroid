// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye3 implements qnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ye3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qnb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (z57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    t6a.q(e);
                    return null;
                }
            case 1:
                return (ve3) obj;
            case 2:
                return (af3) obj;
            case 3:
                return (gg3) obj;
            case 4:
                return (hf3) obj;
            default:
                return (xi9) obj;
        }
    }
}
