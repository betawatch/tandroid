// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0d b;

    public /* synthetic */ zzc(c0d c0dVar, byte b) {
        this.a = b;
        this.b = c0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c0d c0dVar = this.b;
        switch (b) {
            case 0:
                c0dVar.i();
                break;
            default:
                Runnable runnable = c0dVar.d0;
                c0dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
