// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye2 b;

    public /* synthetic */ zya(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                ye2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ye2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ye2Var.a(Boolean.FALSE, null);
                break;
            default:
                pm.h3(new zya(ye2Var, (byte) 2));
                break;
        }
    }
}
