// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yoc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dpc b;

    public /* synthetic */ yoc(dpc dpcVar, byte b) {
        this.a = b;
        this.b = dpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dpc dpcVar = this.b;
        switch (b) {
            case 0:
                dpcVar.P1.O(true);
                break;
            default:
                dpcVar.P1.O(false);
                break;
        }
    }
}
