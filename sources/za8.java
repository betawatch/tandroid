// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class za8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfb b;

    public /* synthetic */ za8(rfb rfbVar, byte b) {
        this.a = b;
        this.b = rfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.dismiss();
                break;
            case 1:
                rfbVar.dismiss();
                break;
            default:
                rfbVar.onBackPressed();
                break;
        }
    }
}
