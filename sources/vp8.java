// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vp8 extends FrameLayout {
    public View a;
    public ArrayList b;
    public up8 c;
    public String d;
    public boolean e;
    public ngc f;
    public boolean h;
    public float n;
    public boolean r;
    public ValueAnimator s;

    public final void a(int i, int i2, String str) {
        tp8 tp8Var = new tp8(this, getContext(), i, i2);
        tp8Var.setContentDescription(str);
        this.b.add(tp8Var);
        addView(tp8Var);
    }

    public final void b(boolean z, boolean z2) {
        if (this.r == z) {
            return;
        }
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.r = z;
        if (!z2) {
            this.n = z ? 1.0f : 0.0f;
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new p18(this, (byte) 12));
        boolean z3 = this.r;
        ValueAnimator valueAnimator2 = this.s;
        if (z3) {
            valueAnimator2.setDuration(450L);
            this.s.setInterpolator(new LinearInterpolator());
        } else {
            valueAnimator2.setDuration(350L);
            this.s.setInterpolator(v43.h);
        }
        this.s.start();
    }

    public final boolean c() {
        ArrayList arrayList = this.b;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            tp8 tp8Var = (tp8) arrayList.get(i);
            if (tp8Var.a != 4) {
                i++;
            } else if (tp8Var.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public final void d(int i, boolean z) {
        ArrayList arrayList = this.b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tp8 tp8Var = (tp8) arrayList.get(i2);
            if (tp8Var.a == i) {
                tp8Var.setVisibility(z ? 0 : 8);
            }
        }
    }

    public final void e() {
        View view = this.a;
        view.setAlpha(this.n);
        view.setTranslationY((1.0f - this.n) * hl.M(16.0f));
        for (int i = 1; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            float f = this.n;
            if (this.r) {
                f = v43.h.getInterpolation(hl.s(f, i - 1, getChildCount() - 1, 3.0f));
            }
            childAt.setAlpha(f);
            childAt.setTranslationY((1.0f - f) * hl.M(24.0f));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.b;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.a.layout(0, 0, i5, i6);
        up8 up8Var = this.c;
        up8Var.layout(i5 - up8Var.getMeasuredWidth(), (i6 - this.c.getMeasuredHeight()) / 2, i5, (this.c.getMeasuredHeight() + i6) / 2);
        int M = (i5 - hl.M(32.33f)) - this.c.getMeasuredWidth();
        int i7 = 0;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            if (((tp8) arrayList.get(i8)).getVisibility() == 0) {
                i7++;
            }
        }
        int min = Math.min(hl.M(c() ? 20.0f : 30.0f), i7 < 2 ? 0 : (M - (hl.M(40.0f) * i7)) / (i7 - 1));
        int D = tn8.D(40.0f, i6, 2);
        int M2 = (hl.M(40.0f) + i6) / 2;
        int M3 = hl.M(12.33f) + (!c() ? ((M - (hl.M(40.0f) * i7)) - ((i7 - 1) * min)) / 2 : 0);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (((tp8) arrayList.get(i9)).getVisibility() == 0) {
                ((tp8) arrayList.get(i9)).layout(M3, D, hl.M(40.0f) + M3, M2);
                M3 = jl9.v(40.0f, min, M3);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(52.0f), TLObject.FLAG_30));
    }

    public void setOnClickListener(ngc ngcVar) {
        this.f = ngcVar;
    }

    public void setShareEnabled(boolean z) {
        if (this.h != z) {
            this.h = z;
            up8 up8Var = this.c;
            up8Var.s = z;
            up8Var.invalidate();
        }
    }
}
