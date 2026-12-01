// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y4d extends d6 {
    public final /* synthetic */ a5d a;

    public y4d(a5d a5dVar) {
        this.a = a5dVar;
    }

    @Override // d6
    public final void b(int i) {
        a5d a5dVar = this.a;
        a87 a87Var = a5dVar.n;
        if (i == -1) {
            a5dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                a5d.Z(a5dVar.d, a87Var, a5dVar.getParentActivity(), a5dVar.r, a5dVar.e);
            }
        } else if (a87Var != null) {
            a87Var.k.with_my_score = false;
            a5dVar.showDialog(ija.B0(a5dVar.getParentActivity(), a87Var, null, false, a5dVar.h));
        }
    }
}
