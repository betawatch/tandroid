// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xob b;

    public /* synthetic */ wob(xob xobVar, byte b) {
        this.a = b;
        this.b = xobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xob xobVar = this.b;
        switch (b) {
            case 0:
                yob yobVar = xobVar.v;
                yobVar.s = 0;
                yobVar.requestLayout();
                zob zobVar = yobVar.O;
                zobVar.L(zobVar.getWidth(), zobVar.getHeight());
                zobVar.requestLayout();
                break;
            case 1:
                yob yobVar2 = xobVar.v;
                yobVar2.s = 0;
                yobVar2.requestLayout();
                zob zobVar2 = yobVar2.O;
                zobVar2.L(zobVar2.getWidth(), zobVar2.getHeight());
                zobVar2.requestLayout();
                break;
            case 2:
                xobVar.v.post(new wob(xobVar, (byte) 3));
                break;
            default:
                xobVar.v.y = true;
                break;
        }
    }
}
