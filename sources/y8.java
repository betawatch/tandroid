// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y8 extends w37 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ b9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, qgb qgbVar, View view) {
        super(context, qgbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        if ((qgbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        kp9 kp9Var = b9Var.N;
        this.h = kp9Var;
        t37 t37Var = this.i;
        if (t37Var != null) {
            t37Var.h(kp9Var);
        }
    }

    @Override // w37
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                break;
            default:
                j37 j37Var = b9Var.c;
                if (j37Var != null) {
                    j37Var.c(true);
                }
                b9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, j37 j37Var, View view) {
        super(context, j37Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        this.f = 8388613;
        kp9 kp9Var = b9Var.N;
        this.h = kp9Var;
        t37 t37Var = this.i;
        if (t37Var != null) {
            t37Var.h(kp9Var);
        }
    }
}
