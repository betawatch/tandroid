// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ygb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zgb b;

    public /* synthetic */ ygb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                ahb ahbVar = zgbVar.v;
                ahbVar.s = 0;
                ahbVar.requestLayout();
                bhb bhbVar = ahbVar.L;
                bhbVar.L(bhbVar.getWidth(), bhbVar.getHeight());
                bhbVar.requestLayout();
                break;
            case 1:
                ahb ahbVar2 = zgbVar.v;
                ahbVar2.s = 0;
                ahbVar2.requestLayout();
                bhb bhbVar2 = ahbVar2.L;
                bhbVar2.L(bhbVar2.getWidth(), bhbVar2.getHeight());
                bhbVar2.requestLayout();
                break;
            case 2:
                zgbVar.v.post(new ygb(zgbVar, (byte) 3));
                break;
            default:
                zgbVar.v.y = true;
                break;
        }
    }
}
