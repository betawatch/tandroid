// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vr1 extends my6 {
    public final /* synthetic */ cv1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr1(cv1 cv1Var, yq1 yq1Var, br1 br1Var) {
        super(yq1Var, br1Var);
        this.x = cv1Var;
    }

    @Override // my6
    public final void l(int i) {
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
