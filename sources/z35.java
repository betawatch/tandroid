// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kfc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ z35(kfc kfcVar, Exception exc, byte b) {
        this.a = b;
        this.b = kfcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                kfcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                kfcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                kfcVar.a(null, exc.getMessage());
                break;
            default:
                kfcVar.a(null, exc.getMessage());
                break;
        }
    }
}
