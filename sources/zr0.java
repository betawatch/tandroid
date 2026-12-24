// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class zr0 extends FrameLayout {
    public ObjectAnimator a;
    public gi9 b;
    public ew c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public io0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        ew ewVar = this.c;
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.setBounds(0, ((int) this.h) - cn.M(25.0f), getMeasuredWidth(), cn.M(5.0f) + getMeasuredHeight());
            ewVar.invalidateOutline();
            ewVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        ew ewVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ewVar, (Property<ew, Float>) FrameLayout.TRANSLATION_Y, ewVar.getTranslationY(), (getMeasuredHeight() - this.h) + cn.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new g0(this, (byte) 27));
        this.a.setDuration(150L);
        this.a.setInterpolator(m93.f);
        this.a.start();
        ds0 ds0Var = ((u02) this).w.p0;
        if (ds0Var != null) {
            ds0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        ew ewVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ewVar, (Property<ew, Float>) FrameLayout.TRANSLATION_Y, ewVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(m93.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - cn.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public uo9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ew ewVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            ewVar.setTranslationY(cn.M(16.0f) + (ewVar.getMeasuredHeight() - ewVar.getPaddingTop()));
            d(true);
            this.n = false;
        }
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        ew ewVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = ewVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        ewVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ew ewVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = ewVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            ewVar.setTranslationY(translationY);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.b.b = i;
        if (this.f) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return !this.f && i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.b.b = 0;
        boolean z = this.f;
        if (z || z) {
            return;
        }
        if (this.c.getTranslationY() > cn.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(io0 io0Var) {
        this.r = io0Var;
        io0Var.s(cn.M(22.0f));
        this.r.r(cn.M(5.0f));
        ew ewVar = this.c;
        co0 co0Var = io0Var.W;
        if (co0Var == null) {
            co0Var = new co0(io0Var, (byte) 0);
            io0Var.W = co0Var;
        }
        ewVar.setOutlineProvider(co0Var);
    }
}
