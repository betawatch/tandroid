// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbb b;

    public /* synthetic */ zab(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wbbVar.s = true;
                wbbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                wbbVar.R = false;
                wbbVar.S = null;
                break;
        }
    }
}
