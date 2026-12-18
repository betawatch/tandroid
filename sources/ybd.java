// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ybd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bcd b;

    public /* synthetic */ ybd(bcd bcdVar, byte b) {
        this.a = b;
        this.b = bcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bcd bcdVar = this.b;
        switch (b) {
            case 0:
                bcdVar.performClick();
                break;
            default:
                bcdVar.h.invalidate();
                bcdVar.n.invalidate();
                bcdVar.e.invalidate();
                break;
        }
    }
}
