// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ w45(ohc ohcVar, Exception exc, byte b) {
        this.a = b;
        this.b = ohcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                ohcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                ohcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                ohcVar.a(null, exc.getMessage());
                break;
            default:
                ohcVar.a(null, exc.getMessage());
                break;
        }
    }
}
