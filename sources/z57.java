// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z57 extends mc9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ a67 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z57(a67 a67Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.j3 = a67Var;
        setOnScrollListener(new hq2(this, (byte) 25));
        i(new y57(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        a67 a67Var = this.j3;
        a67Var.invalidate();
        a67Var.b();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a67 a67Var = this.j3;
        q57 q57Var = a67Var.f;
        sz7 sz7Var = a67Var.e;
        boolean z = a67Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || sz7Var == null || sz7Var.e == null || !sz7Var.f || motionEvent.getY() >= sz7Var.e.getBottom() : z2 || sz7Var == null || sz7Var.e == null || !sz7Var.f || motionEvent.getY() <= sz7Var.e.getTop()) {
            boolean z3 = !this.f3 && py2.e().h(motionEvent, a67Var.b, null, this.o2);
            if (((q57Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && q57Var.N()) {
                if (q57Var.o0 == null) {
                    l24 l24Var = new l24(q57Var, q57Var.f, q57Var.n, q57Var.r, (byte) 1);
                    q57Var.o0 = l24Var;
                    l24Var.a();
                }
                q57Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        a67 a67Var = this.j3;
        boolean g = a67Var.g();
        w86 currentLayoutManager = a67Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (a67Var.J) {
            a67Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            a67Var.I = false;
            a67Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            a67Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            a67Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        a67 a67Var = this.j3;
        sz7 sz7Var = a67Var.e;
        if (sz7Var != null) {
            sz7Var.d = Integer.valueOf(size);
            tb tbVar = sz7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(pl.M(126.0f), pl.q.y * 0.22f);
        a67Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a67 a67Var = this.j3;
        sz7 sz7Var = a67Var.e;
        boolean z = a67Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && sz7Var != null && sz7Var.e != null && sz7Var.f && motionEvent.getY() > sz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && sz7Var != null && sz7Var.e != null && sz7Var.f && motionEvent.getY() < sz7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // mc9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        a67 a67Var = this.j3;
        a67Var.invalidate();
        a67Var.b();
    }
}
