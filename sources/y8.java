// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class y8 extends w57 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ b9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, djb djbVar, View view) {
        super(context, djbVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        if ((djbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        vr9 vr9Var = b9Var.N;
        this.h = vr9Var;
        t57 t57Var = this.i;
        if (t57Var != null) {
            t57Var.g(vr9Var);
        }
    }

    @Override // w57
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                break;
            default:
                j57 j57Var = b9Var.c;
                if (j57Var != null) {
                    j57Var.c(true);
                }
                b9Var.J = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(b9 b9Var, Context context, j57 j57Var, View view) {
        super(context, j57Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b9Var;
        this.f = 8388613;
        vr9 vr9Var = b9Var.N;
        this.h = vr9Var;
        t57 t57Var = this.i;
        if (t57Var != null) {
            t57Var.g(vr9Var);
        }
    }
}
