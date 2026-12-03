// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y8 extends q67 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ b9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, wjb wjbVar, View view) {
        super(context, wjbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        if ((wjbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        ls9 ls9Var = b9Var.N;
        this.h = ls9Var;
        n67 n67Var = this.i;
        if (n67Var != null) {
            n67Var.g(ls9Var);
        }
    }

    @Override // q67
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                break;
            default:
                d67 d67Var = b9Var.c;
                if (d67Var != null) {
                    d67Var.c(true);
                }
                b9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, d67 d67Var, View view) {
        super(context, d67Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        this.f = 8388613;
        ls9 ls9Var = b9Var.N;
        this.h = ls9Var;
        n67 n67Var = this.i;
        if (n67Var != null) {
            n67Var.g(ls9Var);
        }
    }
}
