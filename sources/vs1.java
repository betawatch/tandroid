// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vs1 extends q37 {
    public final /* synthetic */ zv1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs1(zv1 zv1Var, yr1 yr1Var, bs1 bs1Var) {
        super(yr1Var, bs1Var);
        this.l = zv1Var;
    }

    @Override // q37
    public final void e(int i) {
        if (this.l.ub) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
