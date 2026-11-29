// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf2 b;

    public /* synthetic */ xya(wf2 wf2Var, byte b) {
        this.a = b;
        this.b = wf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                wf2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                wf2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                wf2Var.a(Boolean.FALSE, null);
                break;
            default:
                hm.c3(new xya(wf2Var, (byte) 2));
                break;
        }
    }
}
