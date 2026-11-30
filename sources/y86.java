// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y86 extends t44 {
    public final n86 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public m86 w0;

    public y86(Context context, PointF pointF, int i, m86 m86Var, float f, int i2) {
        super(context, pointF);
        n86 n86Var = new n86(context, f);
        this.s0 = n86Var;
        n86Var.setMaxWidth(i2);
        this.w0 = m86Var;
        n86Var.b(i, m86Var, false);
        m();
        this.u0 = 3;
        n86Var.c(3, this.t0);
        addView(n86Var, rwe.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // t44
    public final s44 a() {
        return new x86(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // t44
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // t44
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new o99();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (hl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (hl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = jl9.e(M, 2.0f, getPositionX(), scaleX);
        return new o99(e, jl9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // t44
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // t44
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // t44
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // t44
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
