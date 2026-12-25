// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ yd5(vwc vwcVar, Exception exc, byte b) {
        this.a = b;
        this.b = vwcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                vwcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                vwcVar.a(null, exc.getMessage());
                break;
            default:
                vwcVar.a(null, exc.getMessage());
                break;
        }
    }
}
