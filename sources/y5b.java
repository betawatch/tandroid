// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class y5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b15 b;

    public /* synthetic */ y5b(b15 b15Var, byte b) {
        this.a = b;
        this.b = b15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b15 b15Var = this.b;
        switch (b) {
            case 0:
                b15Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                b15Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                b15Var.a(Boolean.FALSE, null);
                break;
            default:
                nm.h3(new y5b(b15Var, (byte) 2));
                break;
        }
    }
}
