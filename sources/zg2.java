// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg2 implements ak7, td, rd9, sd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh2 b;

    public /* synthetic */ zg2(wh2 wh2Var, byte b) {
        this.a = b;
        this.b = wh2Var;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        wh2 wh2Var = this.b;
        if (wh2Var.getParentActivity() != null) {
            ie9 adapter = wh2Var.c.getAdapter();
            sh2 sh2Var = wh2Var.a;
            if (adapter == sh2Var) {
                return wh2Var.i0(sh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        wh2 wh2Var = this.b;
        switch (b) {
            case 1:
                wh2Var.y0();
                break;
            default:
                wh2Var.finishFragment();
                break;
        }
    }

    @Override // ak7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
