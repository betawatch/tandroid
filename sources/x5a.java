// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;

    public /* synthetic */ x5a(y5a y5aVar, byte b) {
        this.a = b;
        this.b = y5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.dismiss();
                break;
            default:
                y5aVar.b();
                break;
        }
    }
}
