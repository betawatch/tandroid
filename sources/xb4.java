// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc4 b;

    public /* synthetic */ xb4(hc4 hc4Var, byte b) {
        this.a = b;
        this.b = hc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc4 hc4Var = this.b;
        switch (b) {
            case 0:
                hc4Var.v();
                break;
            default:
                hc4Var.requestLayout();
                break;
        }
    }
}
