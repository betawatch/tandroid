// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class va1 extends b4 {
    public final /* synthetic */ wa1 n;

    public va1(wa1 wa1Var) {
        this.n = wa1Var;
    }

    @Override // b4
    public final String i() {
        ua1 ua1Var = (ua1) this.n.a.get();
        if (ua1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ua1Var.a + "]";
    }
}
