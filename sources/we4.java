// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class we4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ we4(ef4 ef4Var, int i, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                sf4 sf4Var = ef4Var.g0;
                if (sf4Var != null) {
                    sf4Var.b(ef4Var, i);
                }
                ef4Var.g();
                break;
            case 1:
                ef4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                ef4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                ef4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
