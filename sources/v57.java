// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class v57 {
    public final /* synthetic */ e a;
    public final /* synthetic */ a67 b;

    public v57(a67 a67Var, e eVar) {
        this.b = a67Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        a67 a67Var = this.b;
        q57 q57Var = a67Var.f;
        if (a67Var.getNeededLayoutManager() != a67Var.getCurrentLayoutManager() && a67Var.a()) {
            if (q57Var.N0 > 0) {
                a67Var.P = true;
                a67Var.o(false);
                return;
            }
            a67Var.b.setLayoutManager(a67Var.getNeededLayoutManager());
        }
        if (z && !a67Var.a()) {
            z = false;
        }
        a67Var.o((!z || q57Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        a67 a67Var = this.b;
        rc6 rc6Var = a67Var.L;
        if (a67Var.b.getLayoutManager() == a67Var.d || !a67Var.K) {
            return;
        }
        pl.r(rc6Var);
        pl.f3(rc6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
