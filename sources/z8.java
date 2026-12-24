// default package

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z8 extends sx4 {
    public final /* synthetic */ byte s = 0;
    public final /* synthetic */ View w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.w = actionMenuItemView;
    }

    @Override // sx4
    public final i3b b() {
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

    @Override // sx4
    public final boolean c() {
        i3b b;
        byte b2 = this.s;
        View view = this.w;
        switch (b2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                pf7 pf7Var = actionMenuItemView.w;
                if (pf7Var == null || !pf7Var.a(actionMenuItemView.n) || (b = b()) == null || !b.a()) {
                }
                break;
            default:
                ((d9) view).d.l();
                break;
        }
        return true;
    }

    @Override // sx4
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
