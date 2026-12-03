// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ wp3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.h = true;
                eq3Var.d(null);
                break;
            case 1:
                eq3Var.d(null);
                break;
            case 2:
                eq3Var.d(null);
                break;
            default:
                eq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
