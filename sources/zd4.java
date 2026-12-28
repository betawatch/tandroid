// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee4 b;

    public /* synthetic */ zd4(ee4 ee4Var, byte b) {
        this.a = b;
        this.b = ee4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ee4 ee4Var = this.b;
        switch (b) {
            case 0:
                ee4Var.a0 = false;
                ee4Var.W = true;
                ee4Var.h();
                break;
            default:
                ee4Var.post(new zd4(ee4Var, b2));
                break;
        }
    }
}
