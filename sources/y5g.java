// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y5g extends y34 {
    public final gf6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final w5g z0;

    public y5g(Context context, PointF pointF, int i, w5g w5gVar, float f, int i2) {
        super(context, pointF);
        gf6 gf6Var = new gf6(context, f);
        this.v0 = gf6Var;
        gf6Var.setMaxWidth(i2);
        gf6Var.e(0, this.x0);
        this.z0 = w5gVar;
        String str = w5gVar.c;
        String a = w5gVar.a();
        gf6Var.d(i, str);
        gf6Var.setText(a);
        m();
        addView(gf6Var, f2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // y34
    public final x34 a() {
        return new x5g(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // y34
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = dja.e(M, 2.0f, getPositionX(), scaleX);
        return new z69(e, dja.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // y34
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // y34
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // y34
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // y34
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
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
        this.w0 = true;
        this.x0 = i;
    }

    @Override // y34
    public void setIsVideo(boolean z) {
        this.v0.setIsVideo(true);
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}
