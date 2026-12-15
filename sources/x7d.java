// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x7d extends g74 {
    public final ek6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final u7d w0;

    public x7d(Context context, PointF pointF, int i, u7d u7dVar, float f, int i2) {
        super(context, pointF);
        ek6 ek6Var = new ek6(context, f);
        this.s0 = ek6Var;
        ek6Var.setMaxWidth(i2);
        ek6Var.e(0, this.u0);
        this.w0 = u7dVar;
        String str = u7dVar.c;
        String a = u7dVar.a();
        ek6Var.d(i, str);
        ek6Var.setText(a);
        m();
        addView(ek6Var, h3f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // g74
    public final f74 a() {
        return new w7d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // g74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // g74
    public af9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new af9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ps9.e(M, 2.0f, getPositionX(), scaleX);
        return new af9(e, ps9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // g74
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // g74
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // g74
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // g74
    public float getStickyPaddingTop() {
        return this.s0.K;
    }

    public int getType() {
        return this.v0;
    }

    public int getTypesCount() {
        return this.s0.getTypesCount() - (!this.t0 ? 1 : 0);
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
        this.t0 = true;
        this.u0 = i;
    }

    @Override // g74
    public void setIsVideo(boolean z) {
        this.s0.setIsVideo(true);
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.v0 = i;
        this.s0.e(i, this.u0);
    }
}
