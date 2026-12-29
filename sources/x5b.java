// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg2 b;

    public /* synthetic */ x5b(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 0:
                kg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                kg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                kg2Var.a(Boolean.FALSE, null);
                break;
            default:
                nm.h3(new x5b(kg2Var, (byte) 2));
                break;
        }
    }
}
