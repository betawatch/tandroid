// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z8 extends w87 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ c9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(c9 c9Var, Context context, fmb fmbVar, View view) {
        super(context, fmbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = c9Var;
        if ((fmbVar.A.x & 32) != 32) {
            View view2 = c9Var.r;
            this.e = view2 == null ? (View) c9Var.n : view2;
        }
        yu9 yu9Var = c9Var.Q;
        this.h = yu9Var;
        t87 t87Var = this.i;
        if (t87Var != null) {
            t87Var.h(yu9Var);
        }
    }

    @Override // w87
    public final void c() {
        byte b = this.l;
        c9 c9Var = this.m;
        switch (b) {
            case 0:
                c9Var.N = null;
                super.c();
                break;
            default:
                j87 j87Var = c9Var.c;
                if (j87Var != null) {
                    j87Var.c(true);
                }
                c9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(c9 c9Var, Context context, j87 j87Var, View view) {
        super(context, j87Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = c9Var;
        this.f = 8388613;
        yu9 yu9Var = c9Var.Q;
        this.h = yu9Var;
        t87 t87Var = this.i;
        if (t87Var != null) {
            t87Var.h(yu9Var);
        }
    }
}
