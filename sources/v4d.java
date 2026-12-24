// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y4d b;

    public /* synthetic */ v4d(y4d y4dVar, byte b) {
        this.a = b;
        this.b = y4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y4d y4dVar = this.b;
        switch (b) {
            case 0:
                y4dVar.performClick();
                break;
            default:
                y4dVar.h.invalidate();
                y4dVar.n.invalidate();
                y4dVar.e.invalidate();
                break;
        }
    }
}
