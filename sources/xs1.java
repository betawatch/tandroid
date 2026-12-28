// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xs1 extends m27 {
    public final /* synthetic */ yv1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(yv1 yv1Var, cs1 cs1Var, fs1 fs1Var) {
        super(cs1Var, fs1Var);
        this.l = yv1Var;
    }

    @Override // m27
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
