// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
