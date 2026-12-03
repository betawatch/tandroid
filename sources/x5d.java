// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x5d extends d6 {
    public final /* synthetic */ z5d a;

    public x5d(z5d z5dVar) {
        this.a = z5dVar;
    }

    @Override // d6
    public final void b(int i) {
        z5d z5dVar = this.a;
        s87 s87Var = z5dVar.n;
        if (i == -1) {
            z5dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                z5d.a0(z5dVar.d, s87Var, z5dVar.getParentActivity(), z5dVar.r, z5dVar.e);
            }
        } else if (s87Var != null) {
            s87Var.k.with_my_score = false;
            z5dVar.showDialog(yja.B0(z5dVar.getParentActivity(), s87Var, null, false, z5dVar.h));
        }
    }
}
