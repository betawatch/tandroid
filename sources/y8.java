// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y8 extends x57 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ b9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, cjb cjbVar, View view) {
        super(context, cjbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        if ((cjbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        tr9 tr9Var = b9Var.N;
        this.h = tr9Var;
        u57 u57Var = this.i;
        if (u57Var != null) {
            u57Var.g(tr9Var);
        }
    }

    @Override // x57
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                break;
            default:
                k57 k57Var = b9Var.c;
                if (k57Var != null) {
                    k57Var.c(true);
                }
                b9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, k57 k57Var, View view) {
        super(context, k57Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        this.f = 8388613;
        tr9 tr9Var = b9Var.N;
        this.h = tr9Var;
        u57 u57Var = this.i;
        if (u57Var != null) {
            u57Var.g(tr9Var);
        }
    }
}
