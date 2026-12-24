// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xu7 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new xu7());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        xq6 xq6Var = (xq6) view;
        long j = ykcVar.y;
        xq6Var.setDelegate(new f12((vpc) ykcVar.H, j, (byte) 11));
        TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(j));
        xq6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? wi6.M0(2131752279, null) : wi6.H(',', "Subscribers", i), z);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.y == ykcVar2.y;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        xq6 xq6Var = new xq6(6, 2, k0cVar, context, true);
        for (int i2 = 0; i2 < xq6Var.getChildCount(); i2++) {
            View childAt = xq6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && wi6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(wi6.a0 ? bm.M(2.7f) : -bm.M(2.7f));
                childAt.setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 1, -1));
            }
        }
        return xq6Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.y == ykcVar2.y;
    }

    @Override // xkc
    public final boolean f() {
        return true;
    }
}
