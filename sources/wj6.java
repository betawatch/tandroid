// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wj6 extends hb4 {
    public final lj6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public kj6 z0;

    public wj6(Context context, PointF pointF, int i, kj6 kj6Var, float f, int i2) {
        super(context, pointF);
        lj6 lj6Var = new lj6(context, f);
        this.v0 = lj6Var;
        lj6Var.setMaxWidth(i2);
        this.z0 = kj6Var;
        lj6Var.b(i, kj6Var, false);
        m();
        this.x0 = 3;
        lj6Var.c(3, this.w0);
        addView(lj6Var, eff.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // hb4
    public final gb4 a() {
        return new vj6(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override // hb4
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        return i == 4 ? !this.y0 ? 1 : 0 : i;
    }

    @Override // hb4
    public sm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new sm9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (cn.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (cn.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = hd9.u(M, 2.0f, getPositionX(), scaleX);
        return new sm9(u, hd9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // hb4
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override // hb4
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override // hb4
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override // hb4
    public float getStickyPaddingTop() {
        return this.v0.h;
    }

    public int getType() {
        return this.x0;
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
        this.y0 = true;
        this.w0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.x0 = i;
        this.v0.c(i, this.w0);
    }
}
