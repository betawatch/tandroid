// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x05 implements m47 {
    public final fh0 a;
    public final om0 b;
    public final wqb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public ooa h;
    public boolean n;
    public boolean r;

    public x05(fh0 fh0Var, om0 om0Var, wqb wqbVar, int i) {
        this.a = fh0Var;
        this.b = om0Var;
        this.c = wqbVar;
        this.d = i;
    }

    @Override // m47
    public final boolean a() {
        return this.n;
    }

    @Override // m47
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z = ooaVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // m47
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // m47
    public final boolean d() {
        return false;
    }

    @Override // m47
    public final boolean e() {
        return true;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, ooa ooaVar, bw5 bw5Var) {
        FrameLayout frameLayout2;
        if (ooaVar == null || ooaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(bw5Var.A instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = ooaVar;
        bw5Var.p = new by0(ooaVar, (byte) 1);
        ooaVar.e(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) bw5Var.A);
        return true;
    }

    @Override // m47
    public final boolean g() {
        return true;
    }

    @Override // m47
    public final int getButtonsGlassBackgroundColor() {
        om0 om0Var = this.b;
        return om0Var.a(om0Var.e);
    }

    @Override // m47
    public final bm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // m47
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // m47
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // m47
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // m47
    public final bm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // m47
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // m47
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // m47
    public final wqb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // m47
    public final int getMenuRise() {
        return hm.L(8.0f);
    }

    @Override // m47
    public final View getMenuView() {
        return this.f;
    }

    @Override // m47
    public final ooa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // m47
    public final boolean h() {
        return true;
    }

    @Override // m47
    public final boolean i() {
        return false;
    }

    @Override // m47
    public final jm0 j(ooa ooaVar) {
        jm0 c = this.a.d.c(ooaVar, null, false);
        c.q(this.b);
        um8.r(c, hm.L(23.0f), 6.0f);
        return c;
    }

    @Override // m47
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = this.a.e;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }
}
