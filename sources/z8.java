// default package

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z8 extends lx4 {
    public final /* synthetic */ byte s = 0;
    public final /* synthetic */ View w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.w = actionMenuItemView;
    }

    @Override // lx4
    public final b2b b() {
        b9 b9Var;
        byte b = this.s;
        View view = this.w;
        switch (b) {
            case 0:
                a9 a9Var = ((ActionMenuItemView) view).y;
                if (a9Var == null || (b9Var = ((c9) a9Var).a.N) == null) {
                    return null;
                }
                return b9Var.a();
            default:
                b9 b9Var2 = ((d9) view).d.M;
                if (b9Var2 != null) {
                    return b9Var2.a();
                }
                return null;
        }
    }

    @Override // lx4
    public final boolean c() {
        b2b b;
        byte b2 = this.s;
        View view = this.w;
        switch (b2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                se7 se7Var = actionMenuItemView.w;
                if (se7Var == null || !se7Var.a(actionMenuItemView.n) || (b = b()) == null || !b.a()) {
                }
                break;
            default:
                ((d9) view).d.l();
                break;
        }
        return true;
    }

    @Override // lx4
    public final boolean d() {
        switch (this.s) {
            case 1:
                e9 e9Var = ((d9) this.w).d;
                if (e9Var.O != null) {
                    return false;
                }
                e9Var.d();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(d9 d9Var, d9 d9Var2) {
        super(d9Var2);
        this.w = d9Var;
    }
}
