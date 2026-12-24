// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5d b;

    public /* synthetic */ v5d(y5d y5dVar, byte b) {
        this.a = b;
        this.b = y5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y5d y5dVar = this.b;
        switch (b) {
            case 0:
                y5dVar.i();
                break;
            default:
                Runnable runnable = y5dVar.d0;
                y5dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
