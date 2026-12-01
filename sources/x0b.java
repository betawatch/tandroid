// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx4 b;

    public /* synthetic */ x0b(wx4 wx4Var, byte b) {
        this.a = b;
        this.b = wx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wx4 wx4Var = this.b;
        switch (b) {
            case 0:
                wx4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                wx4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                gl.d3(new x0b(wx4Var, (byte) 3));
                break;
            default:
                wx4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
