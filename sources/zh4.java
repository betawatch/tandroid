// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi4 b;

    public /* synthetic */ zh4(bi4 bi4Var, byte b) {
        this.a = b;
        this.b = bi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi4 bi4Var = this.b;
        switch (b) {
            case 0:
                bi4Var.d();
                break;
            case 1:
                bi4Var.a();
                break;
            default:
                bi4Var.b(bi4Var.E);
                break;
        }
    }
}
