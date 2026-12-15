// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg2 b;

    public /* synthetic */ y5b(xg2 xg2Var, byte b) {
        this.a = b;
        this.b = xg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg2 xg2Var = this.b;
        switch (b) {
            case 0:
                xg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                xg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                xg2Var.a(Boolean.FALSE, null);
                break;
            default:
                bm.f3(new y5b(xg2Var, (byte) 2));
                break;
        }
    }
}
