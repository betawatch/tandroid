// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg2 b;

    public /* synthetic */ x5b(xg2 xg2Var, byte b) {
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
                bm.f3(new x5b(xg2Var, (byte) 2));
                break;
        }
    }
}
