// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class xp7 extends kua implements vp7, View.OnLayoutChangeListener {
    public final n79 T;
    public View U;
    public wp7 V;
    public oy0 W;
    public int a0;
    public boolean b0;

    public xp7(Context context) {
        super(context, null);
        this.T = new n79((byte) 3);
    }

    public final void R() {
        View view = this.U;
        if (view == null || this.V == null) {
            return;
        }
        this.a0 = (view.getMeasuredHeight() - this.U.getPaddingBottom()) - this.V.getMeasuredHeight();
    }

    @Override // up7
    public final void k(int i, View view) {
        this.T.b = 0;
        oy0 oy0Var = this.W;
        if (oy0Var != null) {
            oy0Var.onStopNestedScroll(view);
        }
    }

    @Override // vp7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        wp7 wp7Var;
        if (view != this.U || (wp7Var = this.V) == null || ((a91) wp7Var).getListView() == null) {
            return;
        }
        ce9 listView = ((a91) this.V).getListView();
        if (this.V.getTop() == this.a0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // up7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0 = true;
        wp7 wp7Var = this.V;
        if (wp7Var != null) {
            wp7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0 = false;
        wp7 wp7Var = this.V;
        if (wp7Var != null) {
            wp7Var.removeOnLayoutChangeListener(this);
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

    @Override // up7
    public final void q(View view, View view2, int i, int i2) {
        this.T.b = i;
    }

    @Override // up7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        wp7 wp7Var;
        if (view != this.U || (wp7Var = this.V) == null || ((a91) wp7Var).getListView() == null) {
            return;
        }
        int top = this.V.getTop();
        if (i2 >= 0) {
            oy0 oy0Var = this.W;
            if (oy0Var != null) {
                oy0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.a0) {
            if (this.W == null || this.U.canScrollVertically(i2)) {
                return;
            }
            this.W.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        ce9 listView = ((a91) this.V).getListView();
        int K0 = ((l96) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            ef9 L = listView.L(K0);
            int top2 = L != null ? L.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(oy0 oy0Var) {
        this.W = oy0Var;
    }

    public void setChildLayout(wp7 wp7Var) {
        if (this.V != wp7Var) {
            this.V = wp7Var;
            if (this.b0 && wp7Var != null) {
                a91 a91Var = (a91) wp7Var;
                if (a91Var.getListView() != null) {
                    a91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.U = view;
        R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // up7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
