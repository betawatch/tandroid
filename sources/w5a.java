// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x5a b;

    public /* synthetic */ w5a(x5a x5aVar, byte b) {
        this.a = b;
        this.b = x5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x5a x5aVar = this.b;
        switch (b) {
            case 0:
                x5aVar.dismiss();
                break;
            default:
                x5aVar.b();
                break;
        }
    }
}
