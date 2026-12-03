// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class y57 extends mc9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ z57 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y57(z57 z57Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.j3 = z57Var;
        setOnScrollListener(new gq2(this, (byte) 25));
        i(new x57(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        z57 z57Var = this.j3;
        z57Var.invalidate();
        z57Var.b();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        z57 z57Var = this.j3;
        p57 p57Var = z57Var.f;
        sz7 sz7Var = z57Var.e;
        boolean z = z57Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || sz7Var == null || sz7Var.e == null || !sz7Var.f || motionEvent.getY() >= sz7Var.e.getBottom() : z2 || sz7Var == null || sz7Var.e == null || !sz7Var.f || motionEvent.getY() <= sz7Var.e.getTop()) {
            boolean z3 = !this.f3 && oy2.e().h(motionEvent, z57Var.b, null, this.o2);
            if (((p57Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && p57Var.N()) {
                if (p57Var.o0 == null) {
                    k24 k24Var = new k24(p57Var, p57Var.f, p57Var.n, p57Var.r, (byte) 1);
                    p57Var.o0 = k24Var;
                    k24Var.a();
                }
                p57Var.o0.b();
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
        z57 z57Var = this.j3;
        boolean g = z57Var.g();
        v86 currentLayoutManager = z57Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (z57Var.J) {
            z57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            z57Var.I = false;
            z57Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            z57Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            z57Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        z57 z57Var = this.j3;
        sz7 sz7Var = z57Var.e;
        if (sz7Var != null) {
            sz7Var.d = Integer.valueOf(size);
            tb tbVar = sz7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(ol.M(126.0f), ol.q.y * 0.22f);
        z57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z57 z57Var = this.j3;
        sz7 sz7Var = z57Var.e;
        boolean z = z57Var.c.t;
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
        z57 z57Var = this.j3;
        z57Var.invalidate();
        z57Var.b();
    }
}
