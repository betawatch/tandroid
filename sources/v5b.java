// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b05 b;

    public /* synthetic */ v5b(b05 b05Var, byte b) {
        this.a = b;
        this.b = b05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b05 b05Var = this.b;
        switch (b) {
            case 0:
                b05Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                b05Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                bm.f3(new v5b(b05Var, (byte) 3));
                break;
            default:
                b05Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
