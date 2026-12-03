// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class x17 implements l27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m27 b;
    public final /* synthetic */ long c;

    public /* synthetic */ x17(m27 m27Var, long j, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = j;
    }

    @Override // l27
    public final void a(t07 t07Var) {
        byte b = this.a;
        long j = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                u17 u17Var = m27Var.j;
                u17Var.t();
                u17Var.t.W((int) j);
                break;
            default:
                u17 u17Var2 = m27Var.j;
                u17Var2.t();
                u17Var2.t.d(j);
                break;
        }
    }
}
