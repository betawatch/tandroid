// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class xp0 extends FrameLayout {
    public ObjectAnimator a;
    public w59 b;
    public ru c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public gm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        ru ruVar = this.c;
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.setBounds(0, ((int) this.h) - ol.M(25.0f), getMeasuredWidth(), ol.M(5.0f) + getMeasuredHeight());
            ruVar.invalidateOutline();
            ruVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        ru ruVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ruVar, (Property<ru, Float>) FrameLayout.TRANSLATION_Y, ruVar.getTranslationY(), (getMeasuredHeight() - this.h) + ol.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new h0(this, (byte) 25));
        this.a.setDuration(150L);
        this.a.setInterpolator(j63.f);
        this.a.start();
        bq0 bq0Var = ((sy1) this).w.m0;
        if (bq0Var != null) {
            bq0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        ru ruVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ruVar, (Property<ru, Float>) FrameLayout.TRANSLATION_Y, ruVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(j63.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - ol.M(24.0f)) {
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
        ru ruVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            ruVar.setTranslationY(ol.M(16.0f) + (ruVar.getMeasuredHeight() - ruVar.getPaddingTop()));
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
        ru ruVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = ruVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        ruVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ru ruVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = ruVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            ruVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > ol.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(gm0 gm0Var) {
        this.r = gm0Var;
        gm0Var.s(ol.M(22.0f));
        this.r.r(ol.M(5.0f));
        ru ruVar = this.c;
        am0 am0Var = gm0Var.T;
        if (am0Var == null) {
            am0Var = new am0(gm0Var, (byte) 0);
            gm0Var.T = am0Var;
        }
        ruVar.setOutlineProvider(am0Var);
    }
}
