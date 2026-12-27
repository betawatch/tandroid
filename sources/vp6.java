// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vp6 extends b6b implements dz7 {
    public final ai9 a0;
    public boolean b0;
    public final /* synthetic */ xp6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp6(xp6 xp6Var, Context context) {
        super(context, null);
        this.c0 = xp6Var;
        this.b0 = true;
        this.a0 = new ai9((byte) 3);
    }

    @Override // cz7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // dz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        qp6 qp6Var;
        xp6 xp6Var = this.c0;
        try {
            if (view == xp6Var.U && (qp6Var = xp6Var.U0) != null && qp6Var.isAttachedToWindow()) {
                oo9 currentListView = xp6Var.U0.getCurrentListView();
                int top = xp6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            mk4.g(th, true);
            an.h3(new m46(this, (byte) 15));
        }
    }

    @Override // cz7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xp6 xp6Var = this.c0;
        if (!z) {
            xp6Var.V0(true);
        } else {
            xp6Var.v0(this.b0);
            this.b0 = false;
        }
    }

    @Override // cz7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // cz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        qp6 qp6Var;
        n4b n4bVar;
        boolean z;
        int i4;
        oo9 currentListView;
        n4b n4bVar2;
        xp6 xp6Var = this.c0;
        if (view != xp6Var.U || (qp6Var = xp6Var.U0) == null || !qp6Var.isAttachedToWindow()) {
            return;
        }
        n4bVar = ((e) xp6Var).simpleActionBar;
        boolean z2 = false;
        if (n4bVar != null) {
            n4bVar2 = ((e) xp6Var).simpleActionBar;
            if (n4bVar2.Q) {
                z = true;
                int top = xp6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        oo9 currentListView2 = xp6Var.U0.getCurrentListView();
                        iArr[1] = i2;
                        if (top > 0) {
                            iArr[1] = 0;
                        }
                        if (currentListView2 == null || (i4 = iArr[1]) <= 0) {
                            return;
                        }
                        currentListView2.scrollBy(0, i4);
                        return;
                    }
                    return;
                }
                if (top <= 0 && (currentListView = xp6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((xh6) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        pp9 N = currentListView.N(K0);
                        int top2 = N != null ? N.a.getTop() : -1;
                        int paddingTop = currentListView.getPaddingTop();
                        if (top2 != paddingTop || K0 != 0) {
                            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
                            currentListView.scrollBy(0, i2);
                            z2 = true;
                        }
                    }
                }
                if (z) {
                    if (z2 || top >= 0) {
                        iArr[1] = i2;
                        return;
                    } else {
                        iArr[1] = i2 - Math.max(top, i2);
                        return;
                    }
                }
                return;
            }
        }
        z = false;
        int top3 = xp6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // cz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
