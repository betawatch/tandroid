// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xd6 extends e74 {
    public final md6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public ld6 w0;

    public xd6(Context context, PointF pointF, int i, ld6 ld6Var, float f, int i2) {
        super(context, pointF);
        md6 md6Var = new md6(context, f);
        this.s0 = md6Var;
        md6Var.setMaxWidth(i2);
        this.w0 = ld6Var;
        md6Var.b(i, ld6Var, false);
        m();
        this.u0 = 3;
        md6Var.c(3, this.t0);
        addView(md6Var, o6f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // e74
    public final d74 a() {
        return new wd6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // e74
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // e74
    public yg9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new yg9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = nu9.e(M, 2.0f, getPositionX(), scaleX);
        return new yg9(e, nu9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // e74
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // e74
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // e74
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // e74
    public float getStickyPaddingTop() {
        return this.s0.h;
    }

    public int getType() {
        return this.u0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void setColor(int i) {
        this.v0 = true;
        this.t0 = i;
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.u0 = i;
        this.s0.c(i, this.t0);
    }
}
