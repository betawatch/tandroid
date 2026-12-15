// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z33 extends cg9 {
    public final /* synthetic */ a43 c;

    public z33(a43 a43Var) {
        this.c = a43Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 3;
    }

    @Override // ig9
    public final int b() {
        a43 a43Var = this.c;
        return a43Var.Q1 ? a43Var.P1.size() + 3 : a43Var.R1 ? 2 : 1;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        TLObject M0;
        String str;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((mvb) view).setText(bm.H2(bm.Q2(hi6.M0(2131742984, null), cyb.F6, 0, new pe2(this, (byte) 21), null), true, bm.M(1.0f), bm.M(1.0f)));
                    return;
                }
                return;
            } else {
                vl5 vl5Var = (vl5) view;
                vl5Var.setTextSize(15.0f);
                vl5Var.setPadding(0, 0, 0, bm.M(2.0f));
                vl5Var.setText(hi6.M0(2131742997, null).replace(":", ""));
                return;
            }
        }
        a43 a43Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) a43Var.P1.get(i - 3);
        long C1 = ab7.C1(peer);
        int i3 = a43Var.a;
        if (C1 > 0) {
            M0 = lj7.s1(i3).X1(Long.valueOf(C1));
            str = hi6.M0(2131742903, null);
        } else {
            M0 = lj7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        jj5 jj5Var = (jj5) view;
        jj5Var.e(M0, null, str, i != b() - 1);
        jj5Var.c(peer == a43Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        a43 a43Var = this.c;
        if (i == 1) {
            mvb mvbVar = new mvb(context);
            ezb.h(cyb.U6, a43Var.H0, mvbVar);
            mvbVar.setTopPadding(17);
            mvbVar.setBottomPadding(17);
            frameLayout = mvbVar;
        } else if (i == 2) {
            frameLayout = new vl5(context, 22);
        } else if (i != 3) {
            boolean z = a43Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            gb9 gb9Var = new gb9(context);
            gb9Var.setAutoRepeat(true);
            gb9Var.f(R.raw.utyan_schedule, rv7.w1, rv7.w1, null);
            gb9Var.d();
            u1Var.addView(gb9Var, h3f.t(rv7.w1, rv7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setText(z ? hi6.a0(null, null, 2131744463, new Object[0]) : hi6.a0(null, null, 2131744460, new Object[0]));
            textView.setTextSize(1, 20.0f);
            ezb.X(textView, cyb.A6, null);
            u1Var.addView(textView, h3f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            ezb.X(textView2, cyb.d5, null);
            textView2.setText(z ? hi6.a0(null, null, 2131743012, new Object[0]) : hi6.a0(null, null, 2131742887, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, h3f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new jj5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new qg9(-1, -2));
        return new nf9(frameLayout);
    }
}
