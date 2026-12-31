// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class y0g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1g b;

    public /* synthetic */ y0g(b1g b1gVar, byte b) {
        this.a = b;
        this.b = b1gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b1g b1gVar = this.b;
        switch (b) {
            case 0:
                b1gVar.i();
                break;
            default:
                Runnable runnable = b1gVar.g0;
                b1gVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
