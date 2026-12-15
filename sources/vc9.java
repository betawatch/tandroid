// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vc9 extends h74 {
    public boolean A0;
    public float B0;
    public iwa s0;
    public ekb t0;
    public ekb u0;
    public sc9 v0;
    public sc9 w0;
    public yd9 x0;
    public gn y0;
    public gn z0;

    @Override // h74, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        iwa iwaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        ekb ekbVar = this.u0;
        if (ekbVar != null) {
            ekbVar.e = (int) ((1.0f - e) * 255.0f);
            ekbVar.setBounds(padding, padding, ((int) iwaVar.a) - padding, ((int) iwaVar.b) - padding);
            this.u0.draw(canvas);
        }
        ekb ekbVar2 = this.t0;
        ekbVar2.e = (int) (e * 255.0f);
        ekbVar2.setBounds(padding, padding, ((int) iwaVar.a) - padding, ((int) iwaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = bm.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        this.v0.d(this.t0.a == 1 ? -1 : -16777216);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            sc9 sc9Var = this.w0;
            sc9Var.h = f2;
            sc9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            sc9 sc9Var2 = this.v0;
            sc9Var2.h = e2;
            sc9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public yd9 getCurrentReaction() {
        return this.x0;
    }

    @Override // h74
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // h74
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - bm.M(84.0f)) / 2.0f);
    }

    @Override // h74
    public bf9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new bf9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new bf9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // h74
    public final void k() {
        iwa iwaVar = this.s0;
        float f = iwaVar.a / 2.0f;
        float f2 = iwaVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0.b(true);
        this.w0.b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0.b(false);
        this.w0.b(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        iwa iwaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) iwaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) iwaVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        ekb ekbVar = this.t0;
        if (z) {
            this.u0 = ekbVar;
            ekb ekbVar2 = new ekb(this);
            this.t0 = ekbVar2;
            if (this.u0.a != 1) {
                ekbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        } else {
            ekbVar.a();
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.A0;
        this.A0 = z2;
        if (!z) {
            this.t0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new fl(this, zArr, (byte) 26));
        ofFloat.addListener(new a98((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(f73.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(yd9 yd9Var, boolean z) {
        if (Objects.equals(this.x0, yd9Var)) {
            return;
        }
        if (!z) {
            this.x0 = yd9Var;
            this.v0.e(yd9Var);
            invalidate();
            return;
        }
        this.x0 = yd9Var;
        this.w0.e(yd9Var);
        sc9 sc9Var = this.v0;
        this.v0 = this.w0;
        this.w0 = sc9Var;
        this.y0.e(true, 0.0f);
        invalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.t0.c(f);
            invalidate();
        }
    }
}
