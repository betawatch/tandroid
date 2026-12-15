// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;
    public final /* synthetic */ oy c;

    public /* synthetic */ z58(b68 b68Var, oy oyVar, byte b) {
        this.a = b;
        this.b = b68Var;
        this.c = oyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.p(oyVar, true);
                break;
            default:
                b68Var.f.f(new z58(b68Var, oyVar, (byte) 0));
                break;
        }
    }
}
