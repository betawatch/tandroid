// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zs1 extends t37 {
    public final /* synthetic */ yv1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(yv1 yv1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
        this.l = yv1Var;
    }

    @Override // t37
    public final void e(int i) {
        if (this.l.zb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
