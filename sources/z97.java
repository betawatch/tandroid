// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class z97 implements ma7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ z97(na7 na7Var, long j, byte b) {
        this.a = b;
        this.b = na7Var;
        this.c = j;
    }

    @Override // ma7
    public final void a(v87 v87Var) {
        byte b = this.a;
        long j = this.c;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                w97 w97Var = na7Var.j;
                w97Var.t();
                w97Var.t.W((int) j);
                break;
            default:
                w97 w97Var2 = na7Var.j;
                w97Var2.t();
                w97Var2.t.c(j);
                break;
        }
    }
}
