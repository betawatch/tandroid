// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toa b;
    public final /* synthetic */ int c;

    public /* synthetic */ yka(toa toaVar, int i, byte b) {
        this.a = b;
        this.b = toaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        toa toaVar = this.b;
        switch (b) {
            case 0:
                toaVar.U0(i, toaVar.m1, toaVar.y1);
                break;
            case 1:
                toaVar.n1(i, false);
                break;
            case 2:
                toaVar.o1(i);
                break;
            case 3:
                toaVar.V0(i, toaVar.m1, toaVar.y1);
                break;
            default:
                toaVar.o1(i);
                break;
        }
    }
}
