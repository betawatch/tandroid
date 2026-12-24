// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zba b;

    public /* synthetic */ yba(zba zbaVar, byte b) {
        this.a = b;
        this.b = zbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zba zbaVar = this.b;
        switch (b) {
            case 0:
                zbaVar.dismiss();
                break;
            default:
                zbaVar.b();
                break;
        }
    }
}
