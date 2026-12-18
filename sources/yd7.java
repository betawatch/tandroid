// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yd7 extends bn9 {
    public boolean j3;
    public boolean k3;
    public int l3;
    public int m3;
    public final /* synthetic */ zd7 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd7(zd7 zd7Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.n3 = zd7Var;
        setOnScrollListener(new gs2(this, (byte) 26));
        i(new xd7(this));
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        zd7 zd7Var = this.n3;
        pd7 pd7Var = zd7Var.f;
        w98 w98Var = zd7Var.e;
        boolean z = zd7Var.c.t;
        boolean z2 = this.k3;
        if (!z ? z2 || w98Var == null || w98Var.e == null || !w98Var.f || motionEvent.getY() >= w98Var.e.getBottom() : z2 || w98Var == null || w98Var.e == null || !w98Var.f || motionEvent.getY() <= w98Var.e.getTop()) {
            boolean z3 = !this.j3 && n03.e().h(motionEvent, zd7Var.b, null, this.r2);
            if (((pd7Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && pd7Var.N()) {
                if (pd7Var.r0 == null) {
                    c64 c64Var = new c64(pd7Var, pd7Var.f, pd7Var.n, pd7Var.r, (byte) 1);
                    pd7Var.r0 = c64Var;
                    c64Var.a();
                }
                pd7Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        zd7 zd7Var = this.n3;
        boolean g = zd7Var.g();
        ug6 currentLayoutManager = zd7Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.m3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zd7Var.M) {
            zd7Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            zd7Var.L = false;
            zd7Var.M = false;
        } else if (K0 != -1 && i6 == this.l3 && i7 - this.m3 != 0) {
            zd7Var.L = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            zd7Var.L = false;
        }
        this.m3 = i7;
        this.l3 = i6;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        zd7 zd7Var = this.n3;
        w98 w98Var = zd7Var.e;
        if (w98Var != null) {
            w98Var.d = Integer.valueOf(size);
            wb wbVar = w98Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(cm.M(126.0f), cm.q.y * 0.22f);
        zd7Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zd7 zd7Var = this.n3;
        w98 w98Var = zd7Var.e;
        boolean z = zd7Var.c.t;
        boolean z2 = this.k3;
        if (z) {
            if (!z2 && w98Var != null && w98Var.e != null && w98Var.f && motionEvent.getY() > w98Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && w98Var != null && w98Var.e != null && w98Var.f && motionEvent.getY() < w98Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        zd7 zd7Var = this.n3;
        zd7Var.invalidate();
        zd7Var.b();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override // bn9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        zd7 zd7Var = this.n3;
        zd7Var.invalidate();
        zd7Var.b();
    }
}
