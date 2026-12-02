// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
