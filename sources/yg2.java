// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg2 implements wm7, re, rg9, sg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh2 b;

    public /* synthetic */ yg2(vh2 vh2Var, byte b) {
        this.a = b;
        this.b = vh2Var;
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        vh2 vh2Var = this.b;
        if (vh2Var.getParentActivity() != null) {
            gh9 adapter = vh2Var.c.getAdapter();
            rh2 rh2Var = vh2Var.a;
            if (adapter == rh2Var) {
                return vh2Var.q0(rh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // wm7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        vh2 vh2Var = this.b;
        switch (b) {
            case 1:
                vh2Var.G0();
                break;
            default:
                vh2Var.finishFragment();
                break;
        }
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
