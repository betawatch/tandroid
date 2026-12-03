// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ycb b;

    public /* synthetic */ xcb(ycb ycbVar, byte b) {
        this.a = b;
        this.b = ycbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ycb ycbVar = this.b;
        switch (b) {
            case 0:
                zcb zcbVar = ycbVar.v;
                zcbVar.s = 0;
                zcbVar.requestLayout();
                adb adbVar = zcbVar.L;
                adbVar.L(adbVar.getWidth(), adbVar.getHeight());
                adbVar.requestLayout();
                break;
            case 1:
                zcb zcbVar2 = ycbVar.v;
                zcbVar2.s = 0;
                zcbVar2.requestLayout();
                adb adbVar2 = zcbVar2.L;
                adbVar2.L(adbVar2.getWidth(), adbVar2.getHeight());
                adbVar2.requestLayout();
                break;
            case 2:
                ycbVar.v.post(new xcb(ycbVar, (byte) 3));
                break;
            default:
                ycbVar.v.y = true;
                break;
        }
    }
}
