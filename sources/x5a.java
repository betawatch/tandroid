// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
