// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w15 implements o37 {
    public final wh0 a;
    public final rm0 b;
    public final ave c;
    public final int d;
    public FrameLayout e;
    public View f;
    public bka h;
    public boolean n;

    public w15(wh0 wh0Var, rm0 rm0Var, ave aveVar, int i) {
        this.a = wh0Var;
        this.b = rm0Var;
        this.c = aveVar;
        this.d = i;
    }

    @Override // o37
    public final boolean a() {
        return false;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        boolean z = bkaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // o37
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // o37
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, bka bkaVar, uv5 uv5Var) {
        FrameLayout frameLayout2;
        if (bkaVar == null || bkaVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(uv5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = bkaVar;
        uv5Var.p = new cy0(bkaVar, (byte) 2);
        bkaVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) uv5Var.H);
        return true;
    }

    @Override // o37
    public final boolean f() {
        return true;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // o37
    public final int getButtonsGlassBackgroundColor() {
        return this.b.m();
    }

    @Override // o37
    public final rm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // o37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // o37
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // o37
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // o37
    public final rm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // o37
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // o37
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // o37
    public final ave getMenuResourcesProvider() {
        return this.c;
    }

    @Override // o37
    public final int getMenuRise() {
        return pm.M(8.0f);
    }

    @Override // o37
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // o37
    public final View getMenuView() {
        return this.f;
    }

    @Override // o37
    public final bka getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // o37
    public final boolean h() {
        return true;
    }

    @Override // o37
    public final boolean i() {
        return true;
    }

    @Override // o37
    public final /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    @Override // o37
    public final boolean k() {
        return false;
    }

    @Override // o37
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        zm0 c = this.a.e.c(bkaVar, null, false);
        c.q(this.b);
        qm8.s(c, pm.M(23.0f), 6.0f);
        return c;
    }

    @Override // o37
    public final boolean n() {
        return false;
    }

    @Override // o37
    public final void setMenuGlassFrostedProgress(float f) {
        l25 l25Var = this.a.f;
        if (l25Var != null) {
            l25Var.l(f);
        }
    }
}
