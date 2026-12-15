// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y77 {
    public final /* synthetic */ e a;
    public final /* synthetic */ d87 b;

    public y77(d87 d87Var, e eVar) {
        this.b = d87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        d87 d87Var = this.b;
        t77 t77Var = d87Var.f;
        if (d87Var.getNeededLayoutManager() != d87Var.getCurrentLayoutManager() && d87Var.a()) {
            if (t77Var.N0 > 0) {
                d87Var.P = true;
                d87Var.o(false);
                return;
            }
            d87Var.b.setLayoutManager(d87Var.getNeededLayoutManager());
        }
        if (z && !d87Var.a()) {
            z = false;
        }
        d87Var.o((!z || t77Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        d87 d87Var = this.b;
        d86 d86Var = d87Var.L;
        if (d87Var.b.getLayoutManager() == d87Var.d || !d87Var.K) {
            return;
        }
        bm.r(d86Var);
        bm.g3(d86Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
