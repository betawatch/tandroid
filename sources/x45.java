// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x45 implements w87 {
    public final oh0 a;
    public final jm0 b;
    public final cyb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public nva h;
    public boolean n;

    public x45(oh0 oh0Var, jm0 jm0Var, cyb cybVar, int i) {
        this.a = oh0Var;
        this.b = jm0Var;
        this.c = cybVar;
        this.d = i;
    }

    @Override // w87
    public final boolean a() {
        return false;
    }

    @Override // w87
    public final void b(nva nvaVar, t7 t7Var) {
        boolean z = nvaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // w87
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    public final boolean d(FrameLayout frameLayout, View view, nva nvaVar, v06 v06Var) {
        FrameLayout frameLayout2;
        if (nvaVar == null || nvaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(v06Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = nvaVar;
        v06Var.p = new ky0(nvaVar, (byte) 2);
        nvaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) v06Var.H);
        return true;
    }

    @Override // w87
    public final boolean e() {
        return true;
    }

    @Override // w87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // w87
    public final boolean g() {
        return true;
    }

    @Override // w87
    public final int getButtonsGlassBackgroundColor() {
        return this.b.K1();
    }

    @Override // w87
    public final jm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // w87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // w87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // w87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // w87
    public final jm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // w87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // w87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // w87
    public final cyb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // w87
    public final int getMenuRise() {
        return bm.M(8.0f);
    }

    @Override // w87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // w87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // w87
    public final View getMenuView() {
        return this.f;
    }

    @Override // w87
    public final nva getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // w87
    public final boolean h() {
        return true;
    }

    @Override // w87
    public final boolean i() {
        return false;
    }

    @Override // w87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // w87
    public final rm0 k(nva nvaVar) {
        rm0 c = this.a.e.c(nvaVar, null, false);
        c.q(this.b);
        ft8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // w87
    public final boolean l() {
        return false;
    }

    @Override // w87
    public final void setMenuGlassFrostedProgress(float f) {
        m55 m55Var = this.a.f;
        if (m55Var != null) {
            m55Var.j(f);
        }
    }
}
