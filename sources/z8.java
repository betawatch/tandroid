// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z8 extends ca7 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ c9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(c9 c9Var, Context context, nob nobVar, View view) {
        super(context, nobVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = c9Var;
        if ((nobVar.A.x & 32) != 32) {
            View view2 = c9Var.r;
            this.e = view2 == null ? (View) c9Var.n : view2;
        }
        sw9 sw9Var = c9Var.Q;
        this.h = sw9Var;
        z97 z97Var = this.i;
        if (z97Var != null) {
            z97Var.h(sw9Var);
        }
    }

    @Override // ca7
    public final void c() {
        byte b = this.l;
        c9 c9Var = this.m;
        switch (b) {
            case 0:
                c9Var.N = null;
                super.c();
                break;
            default:
                p97 p97Var = c9Var.c;
                if (p97Var != null) {
                    p97Var.c(true);
                }
                c9Var.M = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(c9 c9Var, Context context, p97 p97Var, View view) {
        super(context, p97Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = c9Var;
        this.f = 8388613;
        sw9 sw9Var = c9Var.Q;
        this.h = sw9Var;
        z97 z97Var = this.i;
        if (z97Var != null) {
            z97Var.h(sw9Var);
        }
    }
}
