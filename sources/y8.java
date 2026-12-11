// default package

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y8 extends cs4 {
    public final /* synthetic */ byte s = 0;
    public final /* synthetic */ View w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.w = actionMenuItemView;
    }

    @Override // cs4
    public final msa b() {
        a9 a9Var;
        byte b = this.s;
        View view = this.w;
        switch (b) {
            case 0:
                z8 z8Var = ((ActionMenuItemView) view).y;
                if (z8Var == null || (a9Var = ((b9) z8Var).a.K) == null) {
                    return null;
                }
                return a9Var.a();
            default:
                a9 a9Var2 = ((c9) view).d.J;
                if (a9Var2 != null) {
                    return a9Var2.a();
                }
                return null;
        }
    }

    @Override // cs4
    public final boolean c() {
        msa b;
        byte b2 = this.s;
        View view = this.w;
        switch (b2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                l77 l77Var = actionMenuItemView.w;
                if (l77Var == null || !l77Var.a(actionMenuItemView.n) || (b = b()) == null || !b.a()) {
                }
                break;
            default:
                ((c9) view).d.l();
                break;
        }
        return true;
    }

    @Override // cs4
    public final boolean d() {
        switch (this.s) {
            case 1:
                d9 d9Var = ((c9) this.w).d;
                if (d9Var.L != null) {
                    return false;
                }
                d9Var.d();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(c9 c9Var, c9 c9Var2) {
        super(c9Var2);
        this.w = c9Var;
    }
}
