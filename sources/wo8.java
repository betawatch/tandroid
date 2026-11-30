// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp8 b;

    public /* synthetic */ wo8(bp8 bp8Var, byte b) {
        this.a = b;
        this.b = bp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp8 bp8Var = this.b;
        switch (b) {
            case 0:
                mk2 mk2Var = bp8Var.h;
                if (mk2Var != null) {
                    mk2Var.close();
                    break;
                }
                break;
            default:
                bp8Var.a();
                break;
        }
    }
}
