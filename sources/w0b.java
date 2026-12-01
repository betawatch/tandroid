// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx4 b;

    public /* synthetic */ w0b(xx4 xx4Var, byte b) {
        this.a = b;
        this.b = xx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx4 xx4Var = this.b;
        switch (b) {
            case 0:
                xx4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                xx4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                gl.d3(new w0b(xx4Var, (byte) 3));
                break;
            default:
                xx4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
