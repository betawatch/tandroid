// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
