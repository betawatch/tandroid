// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af2 b;

    public /* synthetic */ xza(af2 af2Var, byte b) {
        this.a = b;
        this.b = af2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        af2 af2Var = this.b;
        switch (b) {
            case 0:
                af2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                af2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                af2Var.a(Boolean.FALSE, null);
                break;
            default:
                hl.d3(new xza(af2Var, (byte) 2));
                break;
        }
    }
}
