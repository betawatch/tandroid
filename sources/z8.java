// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class z8 extends b77 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ c9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(c9 c9Var, Context context, jlb jlbVar, View view) {
        super(context, jlbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = c9Var;
        if ((jlbVar.A.x & 32) != 32) {
            View view2 = c9Var.r;
            this.e = view2 == null ? (View) c9Var.n : view2;
        }
        qt9 qt9Var = c9Var.N;
        this.h = qt9Var;
        y67 y67Var = this.i;
        if (y67Var != null) {
            y67Var.h(qt9Var);
        }
    }

    @Override // b77
    public final void c() {
        byte b = this.l;
        c9 c9Var = this.m;
        switch (b) {
            case 0:
                c9Var.K = null;
                super.c();
                break;
            default:
                o67 o67Var = c9Var.c;
                if (o67Var != null) {
                    o67Var.c(true);
                }
                c9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(c9 c9Var, Context context, o67 o67Var, View view) {
        super(context, o67Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = c9Var;
        this.f = 8388613;
        qt9 qt9Var = c9Var.N;
        this.h = qt9Var;
        y67 y67Var = this.i;
        if (y67Var != null) {
            y67Var.h(qt9Var);
        }
    }
}
