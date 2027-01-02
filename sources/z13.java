// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a23 b;
    public final /* synthetic */ c03 c;

    public /* synthetic */ z13(a23 a23Var, c03 c03Var, byte b) {
        this.a = b;
        this.b = a23Var;
        this.c = c03Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c03 c03Var = this.c;
        a23 a23Var = this.b;
        switch (b) {
            case 0:
                l13 l13Var = a23Var.f;
                if (l13Var != null) {
                    l13Var.B(c03Var);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            case 1:
                l13 l13Var2 = a23Var.f;
                if (l13Var2 != null) {
                    l13Var2.B(c03Var);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            default:
                l13 l13Var3 = a23Var.f;
                if (l13Var3 != null) {
                    l13Var3.B(c03Var);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
        }
    }
}
