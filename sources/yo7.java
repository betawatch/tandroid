// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class yo7 extends cqa implements wo7, View.OnLayoutChangeListener {
    public final n59 a0;
    public View b0;
    public xo7 c0;
    public qy0 d0;
    public int e0;
    public boolean f0;

    public yo7(Context context) {
        super(context, null);
        this.a0 = new n59((byte) 3);
    }

    public final void R() {
        View view = this.b0;
        if (view == null || this.c0 == null) {
            return;
        }
        this.e0 = (view.getMeasuredHeight() - this.b0.getPaddingBottom()) - this.c0.getMeasuredHeight();
    }

    @Override // vo7
    public final void k(int i, View view) {
        this.a0.b = 0;
        qy0 qy0Var = this.d0;
        if (qy0Var != null) {
            qy0Var.onStopNestedScroll(view);
        }
    }

    @Override // wo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        xo7 xo7Var;
        if (view != this.b0 || (xo7Var = this.c0) == null || ((e91) xo7Var).getListView() == null) {
            return;
        }
        rb9 listView = ((e91) this.c0).getListView();
        if (this.c0.getTop() == this.e0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // vo7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f0 = true;
        xo7 xo7Var = this.c0;
        if (xo7Var != null) {
            xo7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f0 = false;
        xo7 xo7Var = this.c0;
        if (xo7Var != null) {
            xo7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        R();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        R();
    }

    @Override // vo7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // vo7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        xo7 xo7Var;
        if (view != this.b0 || (xo7Var = this.c0) == null || ((e91) xo7Var).getListView() == null) {
            return;
        }
        int top = this.c0.getTop();
        if (i2 >= 0) {
            qy0 qy0Var = this.d0;
            if (qy0Var != null) {
                qy0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.e0) {
            if (this.d0 == null || this.b0.canScrollVertically(i2)) {
                return;
            }
            this.d0.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        rb9 listView = ((e91) this.c0).getListView();
        int K0 = ((l86) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            rc9 N = listView.N(K0);
            int top2 = N != null ? N.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(qy0 qy0Var) {
        this.d0 = qy0Var;
    }

    public void setChildLayout(xo7 xo7Var) {
        if (this.c0 != xo7Var) {
            this.c0 = xo7Var;
            if (this.f0 && xo7Var != null) {
                e91 e91Var = (e91) xo7Var;
                if (e91Var.getListView() != null) {
                    e91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.b0 = view;
        R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // vo7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
