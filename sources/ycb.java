// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ycb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zcb b;

    public /* synthetic */ ycb(zcb zcbVar, byte b) {
        this.a = b;
        this.b = zcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zcb zcbVar = this.b;
        switch (b) {
            case 0:
                adb adbVar = zcbVar.v;
                adbVar.s = 0;
                adbVar.requestLayout();
                bdb bdbVar = adbVar.L;
                bdbVar.L(bdbVar.getWidth(), bdbVar.getHeight());
                bdbVar.requestLayout();
                break;
            case 1:
                adb adbVar2 = zcbVar.v;
                adbVar2.s = 0;
                adbVar2.requestLayout();
                bdb bdbVar2 = adbVar2.L;
                bdbVar2.L(bdbVar2.getWidth(), bdbVar2.getHeight());
                bdbVar2.requestLayout();
                break;
            case 2:
                zcbVar.v.post(new ycb(zcbVar, (byte) 3));
                break;
            default:
                zcbVar.v.y = true;
                break;
        }
    }
}
