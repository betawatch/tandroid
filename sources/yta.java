// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class yta implements s87 {
    public final vta a;
    public final di0 b;
    public final wie c;
    public final nn0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public yta(vta vtaVar, di0 di0Var, wie wieVar) {
        this.a = vtaVar;
        this.b = di0Var;
        this.c = wieVar;
        this.d = ksg.m(wieVar);
    }

    @Override // s87
    public final boolean a() {
        return this instanceof zta;
    }

    @Override // s87
    public final void b(vta vtaVar, r7 r7Var) {
        boolean z = vtaVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // s87
    public boolean c(r7 r7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // s87
    public final boolean d() {
        return false;
    }

    public void e(View view, boolean z) {
        if (z) {
            this.h = view.getVisibility();
            view.setVisibility(4);
        } else if (view.getVisibility() == 4) {
            view.setVisibility(this.h);
        }
    }

    @Override // s87
    public final boolean f() {
        return false;
    }

    @Override // s87
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // s87
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = this.d;
        return nn0Var.a(nn0Var.e);
    }

    @Override // s87
    public final an0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // s87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // s87
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // s87
    public final an0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // s87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // s87
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // s87
    public View getMenuLiftedView() {
        return null;
    }

    @Override // s87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // s87
    public final wie getMenuResourcesProvider() {
        return this.c;
    }

    @Override // s87
    public final int getMenuRise() {
        return 0;
    }

    @Override // s87
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // s87
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // s87
    public View getMenuView() {
        return this.e;
    }

    @Override // s87
    public final vta getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // s87
    public final boolean h() {
        return true;
    }

    @Override // s87
    public final boolean i() {
        return false;
    }

    @Override // s87
    public /* synthetic */ float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override // s87
    public boolean k() {
        View view = this.e;
        if (view == null || this.n) {
            return false;
        }
        int[] iArr = this.x;
        view.getLocationOnScreen(iArr);
        View view2 = this.e;
        Rect rect = this.y;
        view2.getWindowVisibleDisplayFrame(rect);
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : nm.q.y / 2);
    }

    @Override // s87
    public final boolean l(r7 r7Var) {
        return !(this instanceof zta);
    }

    @Override // s87
    public final in0 m(vta vtaVar) {
        in0 c = this.b.e.c(vtaVar, null, false);
        c.q(this.d);
        vs8.s(c, nm.M(21.0f), 6.0f);
        return c;
    }

    @Override // s87
    public final boolean n() {
        return false;
    }

    @Override // s87
    public final void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = this.b.f;
        if (a75Var != null) {
            a75Var.k(f);
        }
    }
}
