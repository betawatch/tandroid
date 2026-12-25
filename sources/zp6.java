// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zp6 extends j5b implements sy7 {
    public final gh9 a0;
    public boolean b0;
    public final /* synthetic */ bq6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp6(bq6 bq6Var, Context context) {
        super(context, null);
        this.c0 = bq6Var;
        this.b0 = true;
        this.a0 = new gh9((byte) 3);
    }

    @Override // ry7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // sy7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        up6 up6Var;
        bq6 bq6Var = this.c0;
        try {
            if (view == bq6Var.U && (up6Var = bq6Var.U0) != null && up6Var.isAttachedToWindow()) {
                un9 currentListView = bq6Var.U0.getCurrentListView();
                int top = bq6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            rk4.g(th, true);
            cn.g3(new q46(this, (byte) 17));
        }
    }

    @Override // ry7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bq6 bq6Var = this.c0;
        if (!z) {
            bq6Var.V0(true);
        } else {
            bq6Var.v0(this.b0);
            this.b0 = false;
        }
    }

    @Override // ry7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // ry7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        up6 up6Var;
        v3b v3bVar;
        boolean z;
        int i4;
        un9 currentListView;
        v3b v3bVar2;
        bq6 bq6Var = this.c0;
        if (view != bq6Var.U || (up6Var = bq6Var.U0) == null || !up6Var.isAttachedToWindow()) {
            return;
        }
        v3bVar = ((e) bq6Var).simpleActionBar;
        boolean z2 = false;
        if (v3bVar != null) {
            v3bVar2 = ((e) bq6Var).simpleActionBar;
            if (v3bVar2.Q) {
                z = true;
                int top = bq6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        un9 currentListView2 = bq6Var.U0.getCurrentListView();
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
                if (top <= 0 && (currentListView = bq6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((bi6) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        vo9 N = currentListView.N(K0);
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
        int top3 = bq6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // ry7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
