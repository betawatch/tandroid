// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
