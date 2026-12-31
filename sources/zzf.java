// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0g b;

    public /* synthetic */ zzf(c0g c0gVar, byte b) {
        this.a = b;
        this.b = c0gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c0g c0gVar = this.b;
        switch (b) {
            case 0:
                c0gVar.performClick();
                break;
            default:
                c0gVar.h.invalidate();
                c0gVar.n.invalidate();
                c0gVar.e.invalidate();
                break;
        }
    }
}
