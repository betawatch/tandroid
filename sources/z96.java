// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;

    public /* synthetic */ z96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                da6Var.b();
                break;
            default:
                da6Var.c();
                break;
        }
    }
}
