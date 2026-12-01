// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
