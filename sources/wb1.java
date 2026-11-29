// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb1 implements mt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wb1(cm7 cm7Var, bm7 bm7Var) {
        this.a = (byte) 1;
        this.b = cm7Var;
    }

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                cm7 cm7Var = (cm7) obj4;
                cm7.h.set(cm7Var, null);
                cm7Var.f(null);
                break;
            default:
                ((c7a) obj4).b();
                break;
        }
        return iccVar;
    }

    public /* synthetic */ wb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
