// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class z4b implements qf7 {
    public final w4b a;
    public final wi0 b;
    public final krd c;
    public final jo0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public z4b(w4b w4bVar, wi0 wi0Var, krd krdVar) {
        this.a = w4bVar;
        this.b = wi0Var;
        this.c = krdVar;
        this.d = r1g.m(krdVar);
    }

    @Override // qf7
    public final boolean a() {
        return this instanceof a5b;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z = w4bVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // qf7
    public boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // qf7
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

    @Override // qf7
    public final boolean f() {
        return false;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // qf7
    public final int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = this.d;
        return jo0Var.a(jo0Var.e);
    }

    @Override // qf7
    public final wn0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // qf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // qf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public final wn0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // qf7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // qf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // qf7
    public final krd getMenuResourcesProvider() {
        return this.c;
    }

    @Override // qf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // qf7
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // qf7
    public View getMenuView() {
        return this.e;
    }

    @Override // qf7
    public final w4b getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // qf7
    public final boolean h() {
        return true;
    }

    @Override // qf7
    public final boolean i() {
        return false;
    }

    @Override // qf7
    public /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override // qf7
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
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : an.q.y / 2);
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return !(this instanceof a5b);
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        eo0 c = this.b.e.c(w4bVar, null, false);
        c.q(this.d);
        g19.s(c, an.M(21.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    @Override // qf7
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.b.f;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }
}
