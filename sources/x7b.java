// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class x7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t8b b;

    public /* synthetic */ x7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                t8bVar.s = true;
                t8bVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                t8bVar.R = false;
                t8bVar.S = null;
                break;
        }
    }
}
