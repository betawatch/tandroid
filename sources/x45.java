// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ x45(lhc lhcVar, Exception exc, byte b) {
        this.a = b;
        this.b = lhcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                lhcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                lhcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                lhcVar.a(null, exc.getMessage());
                break;
            default:
                lhcVar.a(null, exc.getMessage());
                break;
        }
    }
}
