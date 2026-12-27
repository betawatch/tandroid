// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class xh2 extends FrameLayout {
    public epe a;
    public float b;
    public boolean c;
    public float d;
    public ValueAnimator e;

    public abstract void a(boolean z);

    public final void b(boolean z) {
        this.c = z;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            this.e = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.e = ofFloat;
        ofFloat.addUpdateListener(new vu1(this, (byte) 12));
        this.e.setInterpolator(d93.h);
        this.e.setDuration(320L);
        this.e.addListener(new a8((byte) 18, (Object) this, z));
        this.e.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.b);
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.c;
    }

    public void setShown(float f) {
        this.b = f;
        epe epeVar = this.a;
        if (epeVar != null) {
            epeVar.setPivotX(epeVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(an.V1(0.8f, 1.0f, f));
            this.a.setScaleY(an.V1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(epe epeVar) {
        this.a = epeVar;
        addView(epeVar, tzg.c(-1.0f, -1));
    }
}
