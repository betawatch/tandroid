// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class ws7 extends oya implements us7, View.OnLayoutChangeListener {
    public final mb9 U;
    public View V;
    public vs7 W;
    public py0 a0;
    public int b0;
    public boolean c0;

    public ws7(Context context) {
        super(context, null);
        this.U = new mb9((byte) 3);
    }

    public final void R() {
        View view = this.V;
        if (view == null || this.W == null) {
            return;
        }
        this.b0 = (view.getMeasuredHeight() - this.V.getPaddingBottom()) - this.W.getMeasuredHeight();
    }

    @Override // ts7
    public final void k(int i, View view) {
        this.U.b = 0;
        py0 py0Var = this.a0;
        if (py0Var != null) {
            py0Var.onStopNestedScroll(view);
        }
    }

    @Override // us7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        vs7 vs7Var;
        if (view != this.V || (vs7Var = this.W) == null || ((g91) vs7Var).getListView() == null) {
            return;
        }
        bi9 listView = ((g91) this.W).getListView();
        if (this.W.getTop() == this.b0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // ts7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0 = true;
        vs7 vs7Var = this.W;
        if (vs7Var != null) {
            vs7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c0 = false;
        vs7 vs7Var = this.W;
        if (vs7Var != null) {
            vs7Var.removeOnLayoutChangeListener(this);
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

    @Override // ts7
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override // ts7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        vs7 vs7Var;
        if (view != this.V || (vs7Var = this.W) == null || ((g91) vs7Var).getListView() == null) {
            return;
        }
        int top = this.W.getTop();
        if (i2 >= 0) {
            py0 py0Var = this.a0;
            if (py0Var != null) {
                py0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.b0) {
            if (this.a0 == null || this.V.canScrollVertically(i2)) {
                return;
            }
            this.a0.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        bi9 listView = ((g91) this.W).getListView();
        int K0 = ((cc6) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            cj9 N = listView.N(K0);
            int top2 = N != null ? N.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(py0 py0Var) {
        this.a0 = py0Var;
    }

    public void setChildLayout(vs7 vs7Var) {
        if (this.W != vs7Var) {
            this.W = vs7Var;
            if (this.c0 && vs7Var != null) {
                g91 g91Var = (g91) vs7Var;
                if (g91Var.getListView() != null) {
                    g91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.V = view;
        R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // ts7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
