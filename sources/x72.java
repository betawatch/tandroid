// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x72 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x72(v82 v82Var, int i, byte b) {
        this.a = b;
        this.b = v82Var;
        this.c = i;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.w0(i, (tp8) obj);
                break;
            default:
                v82Var.w0(i, new yp8((String) obj));
                break;
        }
    }
}
