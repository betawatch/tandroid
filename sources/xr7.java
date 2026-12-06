// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xr7 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new xr7());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        co6 co6Var = (co6) view;
        long j = yfcVar.y;
        co6Var.setDelegate(new m12((fkc) yfcVar.H, j, (byte) 10));
        TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(j));
        co6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? fg6.M0(2131752281, null) : fg6.H(',', "Subscribers", i), z);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.y == yfcVar2.y;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        co6 co6Var = new co6(context, 6, 2, true, nvbVar);
        for (int i2 = 0; i2 < co6Var.getChildCount(); i2++) {
            View childAt = co6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && fg6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = ul.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(fg6.a0 ? ul.M(2.7f) : -ul.M(2.7f));
                childAt.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, -1));
            }
        }
        return co6Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.y == yfcVar2.y;
    }

    @Override // xfc
    public final boolean f() {
        return true;
    }
}
