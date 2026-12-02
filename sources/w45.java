// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
