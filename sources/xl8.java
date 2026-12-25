// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysb b;

    public /* synthetic */ xl8(ysb ysbVar, byte b) {
        this.a = b;
        this.b = ysbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ysb ysbVar = this.b;
        switch (b) {
            case 0:
                ysbVar.dismiss();
                break;
            case 1:
                ysbVar.dismiss();
                break;
            default:
                ysbVar.onBackPressed();
                break;
        }
    }
}
