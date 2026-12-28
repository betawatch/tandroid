// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xt7 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new xt7());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        kq6 kq6Var = (kq6) view;
        long j = d3fVar.y;
        kq6Var.setDelegate(new j12((w7f) d3fVar.H, j, (byte) 10));
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(j));
        kq6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? ki6.M0(2131752247, null) : ki6.H(',', "Subscribers", i), z);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.y == d3fVar2.y;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        kq6 kq6Var = new kq6(6, 2, wieVar, context, true);
        for (int i2 = 0; i2 < kq6Var.getChildCount(); i2++) {
            View childAt = kq6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && ki6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = nm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(ki6.a0 ? nm.M(2.7f) : -nm.M(2.7f));
                childAt.setBackground(aje.d0(aje.u0(aje.c6, wieVar), 1, -1));
            }
        }
        return kq6Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.y == d3fVar2.y;
    }

    @Override // c3f
    public final boolean f() {
        return true;
    }
}
