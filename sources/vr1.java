// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vr1 extends lx6 {
    public final /* synthetic */ cv1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr1(cv1 cv1Var, yq1 yq1Var, br1 br1Var) {
        super(yq1Var, br1Var);
        this.x = cv1Var;
    }

    @Override // lx6
    public final void l(int i) {
        if (this.x.ob) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
