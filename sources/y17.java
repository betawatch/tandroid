// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class y17 implements m27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n27 b;
    public final /* synthetic */ long c;

    public /* synthetic */ y17(n27 n27Var, long j, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = j;
    }

    @Override // m27
    public final void a(u07 u07Var) {
        byte b = this.a;
        long j = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                v17 v17Var = n27Var.j;
                v17Var.t();
                v17Var.t.W((int) j);
                break;
            default:
                v17 v17Var2 = n27Var.j;
                v17Var2.t();
                v17Var2.t.d(j);
                break;
        }
    }
}
