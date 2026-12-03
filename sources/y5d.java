// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class y5d extends d6 {
    public final /* synthetic */ a6d a;

    public y5d(a6d a6dVar) {
        this.a = a6dVar;
    }

    @Override // d6
    public final void b(int i) {
        a6d a6dVar = this.a;
        t87 t87Var = a6dVar.n;
        if (i == -1) {
            a6dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                a6d.a0(a6dVar.d, t87Var, a6dVar.getParentActivity(), a6dVar.r, a6dVar.e);
            }
        } else if (t87Var != null) {
            t87Var.k.with_my_score = false;
            a6dVar.showDialog(zja.B0(a6dVar.getParentActivity(), t87Var, null, false, a6dVar.h));
        }
    }
}
