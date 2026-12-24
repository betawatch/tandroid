// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zib b;

    public /* synthetic */ yib(zib zibVar, byte b) {
        this.a = b;
        this.b = zibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zib zibVar = this.b;
        switch (b) {
            case 0:
                ajb ajbVar = zibVar.v;
                ajbVar.s = 0;
                ajbVar.requestLayout();
                bjb bjbVar = ajbVar.L;
                bjbVar.L(bjbVar.getWidth(), bjbVar.getHeight());
                bjbVar.requestLayout();
                break;
            case 1:
                ajb ajbVar2 = zibVar.v;
                ajbVar2.s = 0;
                ajbVar2.requestLayout();
                bjb bjbVar2 = ajbVar2.L;
                bjbVar2.L(bjbVar2.getWidth(), bjbVar2.getHeight());
                bjbVar2.requestLayout();
                break;
            case 2:
                zibVar.v.post(new yib(zibVar, (byte) 3));
                break;
            default:
                zibVar.v.y = true;
                break;
        }
    }
}
