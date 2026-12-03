// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class y8 extends p67 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ b9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, vjb vjbVar, View view) {
        super(context, vjbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        if ((vjbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        ks9 ks9Var = b9Var.N;
        this.h = ks9Var;
        m67 m67Var = this.i;
        if (m67Var != null) {
            m67Var.g(ks9Var);
        }
    }

    @Override // p67
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                break;
            default:
                c67 c67Var = b9Var.c;
                if (c67Var != null) {
                    c67Var.c(true);
                }
                b9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, c67 c67Var, View view) {
        super(context, c67Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        this.f = 8388613;
        ks9 ks9Var = b9Var.N;
        this.h = ks9Var;
        m67 m67Var = this.i;
        if (m67Var != null) {
            m67Var.g(ks9Var);
        }
    }
}
