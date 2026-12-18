// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class zq0 extends FrameLayout {
    public ObjectAnimator a;
    public mg9 b;
    public ev c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public hn0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        ev evVar = this.c;
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.setBounds(0, ((int) this.h) - cm.M(25.0f), getMeasuredWidth(), cm.M(5.0f) + getMeasuredHeight());
            evVar.invalidateOutline();
            evVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        ev evVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(evVar, (Property<ev, Float>) FrameLayout.TRANSLATION_Y, evVar.getTranslationY(), (getMeasuredHeight() - this.h) + cm.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new g0(this, (byte) 25));
        this.a.setDuration(150L);
        this.a.setInterpolator(i83.f);
        this.a.start();
        dr0 dr0Var = ((wz1) this).w.p0;
        if (dr0Var != null) {
            dr0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        ev evVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(evVar, (Property<ev, Float>) FrameLayout.TRANSLATION_Y, evVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(i83.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - cm.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public bn9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ev evVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            evVar.setTranslationY(cm.M(16.0f) + (evVar.getMeasuredHeight() - evVar.getPaddingTop()));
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
        ev evVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = evVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        evVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ev evVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = evVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            evVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > cm.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(hn0 hn0Var) {
        this.r = hn0Var;
        hn0Var.s(cm.M(22.0f));
        this.r.r(cm.M(5.0f));
        ev evVar = this.c;
        bn0 bn0Var = hn0Var.X;
        if (bn0Var == null) {
            bn0Var = new bn0(hn0Var, (byte) 0);
            hn0Var.X = bn0Var;
        }
        evVar.setOutlineProvider(bn0Var);
    }
}
