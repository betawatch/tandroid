// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs8 b;

    public /* synthetic */ xr8(cs8 cs8Var, byte b) {
        this.a = b;
        this.b = cs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cs8 cs8Var = this.b;
        switch (b) {
            case 0:
                tl2 tl2Var = cs8Var.h;
                if (tl2Var != null) {
                    tl2Var.close();
                    break;
                }
                break;
            default:
                cs8Var.a();
                break;
        }
    }
}
