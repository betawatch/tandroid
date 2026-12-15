// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xla b;

    public /* synthetic */ wla(xla xlaVar, byte b) {
        this.a = b;
        this.b = xlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xla xlaVar = this.b;
        switch (b) {
            case 0:
                if (xlaVar.x) {
                    xlaVar.d();
                    break;
                }
                break;
            default:
                xlaVar.invalidateSelf();
                break;
        }
    }
}
