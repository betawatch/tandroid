// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y58 implements wy2 {
    public final /* synthetic */ so1 a;

    public y58(so1 so1Var) {
        this.a = so1Var;
    }

    @Override // wy2
    public final jz2 getContext() {
        return y44.a;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof xk9;
        so1 so1Var = this.a;
        if (z) {
            so1Var.a(null, ((xk9) obj).a);
        } else {
            so1Var.a(obj, null);
        }
    }
}
