// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zs1 extends v07 {
    public final /* synthetic */ gw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(gw1 gw1Var, cs1 cs1Var, fs1 fs1Var) {
        super(cs1Var, fs1Var);
        this.x = gw1Var;
    }

    @Override // v07
    public final void p(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
