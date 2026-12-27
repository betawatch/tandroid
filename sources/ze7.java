// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ze7 {
    public final /* synthetic */ e a;
    public final /* synthetic */ df7 b;

    public ze7(df7 df7Var, e eVar) {
        this.b = df7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        df7 df7Var = this.b;
        ue7 ue7Var = df7Var.f;
        if (df7Var.getNeededLayoutManager() != df7Var.getCurrentLayoutManager() && df7Var.a()) {
            if (ue7Var.Q0 > 0) {
                df7Var.S = true;
                df7Var.o(false);
                return;
            }
            df7Var.b.setLayoutManager(df7Var.getNeededLayoutManager());
        }
        if (z && !df7Var.a()) {
            z = false;
        }
        df7Var.o((!z || ue7Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        df7 df7Var = this.b;
        c57 c57Var = df7Var.O;
        if (df7Var.b.getLayoutManager() == df7Var.d || !df7Var.N) {
            return;
        }
        an.r(c57Var);
        an.i3(c57Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
