// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x57 extends lc9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ y57 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x57(y57 y57Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.j3 = y57Var;
        setOnScrollListener(new gq2(this, (byte) 25));
        i(new w57(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        y57 y57Var = this.j3;
        y57Var.invalidate();
        y57Var.b();
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y57 y57Var = this.j3;
        o57 o57Var = y57Var.f;
        rz7 rz7Var = y57Var.e;
        boolean z = y57Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || rz7Var == null || rz7Var.e == null || !rz7Var.f || motionEvent.getY() >= rz7Var.e.getBottom() : z2 || rz7Var == null || rz7Var.e == null || !rz7Var.f || motionEvent.getY() <= rz7Var.e.getTop()) {
            boolean z3 = !this.f3 && oy2.e().h(motionEvent, y57Var.b, null, this.o2);
            if (((o57Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && o57Var.N()) {
                if (o57Var.o0 == null) {
                    k24 k24Var = new k24(o57Var, o57Var.f, o57Var.n, o57Var.r, (byte) 1);
                    o57Var.o0 = k24Var;
                    k24Var.a();
                }
                o57Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        y57 y57Var = this.j3;
        boolean g = y57Var.g();
        u86 currentLayoutManager = y57Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (y57Var.J) {
            y57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            y57Var.I = false;
            y57Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            y57Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            y57Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        y57 y57Var = this.j3;
        rz7 rz7Var = y57Var.e;
        if (rz7Var != null) {
            rz7Var.d = Integer.valueOf(size);
            tb tbVar = rz7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(ol.M(126.0f), ol.q.y * 0.22f);
        y57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y57 y57Var = this.j3;
        rz7 rz7Var = y57Var.e;
        boolean z = y57Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && rz7Var != null && rz7Var.e != null && rz7Var.f && motionEvent.getY() > rz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && rz7Var != null && rz7Var.e != null && rz7Var.f && motionEvent.getY() < rz7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // lc9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        y57 y57Var = this.j3;
        y57Var.invalidate();
        y57Var.b();
    }
}
