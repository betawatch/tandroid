// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y8 extends q47 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ b9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, ahb ahbVar, View view) {
        super(context, ahbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        if ((ahbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        tp9 tp9Var = b9Var.N;
        this.h = tp9Var;
        n47 n47Var = this.i;
        if (n47Var != null) {
            n47Var.h(tp9Var);
        }
    }

    @Override // q47
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                break;
            default:
                d47 d47Var = b9Var.c;
                if (d47Var != null) {
                    d47Var.c(true);
                }
                b9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, d47 d47Var, View view) {
        super(context, d47Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        this.f = 8388613;
        tp9 tp9Var = b9Var.N;
        this.h = tp9Var;
        n47 n47Var = this.i;
        if (n47Var != null) {
            n47Var.h(tp9Var);
        }
    }
}
