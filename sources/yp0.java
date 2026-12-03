// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class yp0 extends FrameLayout {
    public ObjectAnimator a;
    public w59 b;
    public su c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public hm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        su suVar = this.c;
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.setBounds(0, ((int) this.h) - pl.M(25.0f), getMeasuredWidth(), pl.M(5.0f) + getMeasuredHeight());
            suVar.invalidateOutline();
            suVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        su suVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(suVar, (Property<su, Float>) FrameLayout.TRANSLATION_Y, suVar.getTranslationY(), (getMeasuredHeight() - this.h) + pl.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new h0(this, (byte) 25));
        this.a.setDuration(150L);
        this.a.setInterpolator(k63.f);
        this.a.start();
        cq0 cq0Var = ((ty1) this).w.m0;
        if (cq0Var != null) {
            cq0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        su suVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(suVar, (Property<su, Float>) FrameLayout.TRANSLATION_Y, suVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(k63.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - pl.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public mc9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        su suVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            suVar.setTranslationY(pl.M(16.0f) + (suVar.getMeasuredHeight() - suVar.getPaddingTop()));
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
        su suVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = suVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        suVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        su suVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = suVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            suVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > pl.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(hm0 hm0Var) {
        this.r = hm0Var;
        hm0Var.s(pl.M(22.0f));
        this.r.r(pl.M(5.0f));
        su suVar = this.c;
        bm0 bm0Var = hm0Var.T;
        if (bm0Var == null) {
            bm0Var = new bm0(hm0Var, (byte) 0);
            hm0Var.T = bm0Var;
        }
        suVar.setOutlineProvider(bm0Var);
    }
}
