// default package

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x8 extends nt4 {
    public final /* synthetic */ byte s = 0;
    public final /* synthetic */ View w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.w = actionMenuItemView;
    }

    @Override // nt4
    public final csa b() {
        z8 z8Var;
        byte b = this.s;
        View view = this.w;
        switch (b) {
            case 0:
                y8 y8Var = ((ActionMenuItemView) view).y;
                if (y8Var == null || (z8Var = ((a9) y8Var).a.N) == null) {
                    return null;
                }
                return z8Var.a();
            default:
                z8 z8Var2 = ((b9) view).d.M;
                if (z8Var2 != null) {
                    return z8Var2.a();
                }
                return null;
        }
    }

    @Override // nt4
    public final boolean c() {
        csa b;
        byte b2 = this.s;
        View view = this.w;
        switch (b2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                i87 i87Var = actionMenuItemView.w;
                if (i87Var == null || !i87Var.a(actionMenuItemView.n) || (b = b()) == null || !b.a()) {
                }
                break;
            default:
                ((b9) view).d.l();
                break;
        }
        return true;
    }

    @Override // nt4
    public final boolean d() {
        switch (this.s) {
            case 1:
                c9 c9Var = ((b9) this.w).d;
                if (c9Var.O != null) {
                    return false;
                }
                c9Var.f();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(b9 b9Var, b9 b9Var2) {
        super(b9Var2);
        this.w = b9Var;
    }
}
