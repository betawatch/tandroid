// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z33 extends dg9 {
    public final /* synthetic */ a43 c;

    public z33(a43 a43Var) {
        this.c = a43Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 3;
    }

    @Override // jg9
    public final int b() {
        a43 a43Var = this.c;
        return a43Var.Q1 ? a43Var.P1.size() + 3 : a43Var.R1 ? 2 : 1;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLObject M0;
        String str;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((ovb) view).setText(bm.H2(bm.Q2(ii6.M0(2131742984, null), eyb.F6, 0, new pe2(this, (byte) 21), null), true, bm.M(1.0f), bm.M(1.0f)));
                    return;
                }
                return;
            } else {
                wl5 wl5Var = (wl5) view;
                wl5Var.setTextSize(15.0f);
                wl5Var.setPadding(0, 0, 0, bm.M(2.0f));
                wl5Var.setText(ii6.M0(2131742997, null).replace(":", ""));
                return;
            }
        }
        a43 a43Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) a43Var.P1.get(i - 3);
        long C1 = bb7.C1(peer);
        int i3 = a43Var.a;
        if (C1 > 0) {
            M0 = mj7.s1(i3).X1(Long.valueOf(C1));
            str = ii6.M0(2131742903, null);
        } else {
            M0 = mj7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        kj5 kj5Var = (kj5) view;
        kj5Var.e(M0, null, str, i != b() - 1);
        kj5Var.c(peer == a43Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        a43 a43Var = this.c;
        if (i == 1) {
            ovb ovbVar = new ovb(context);
            gzb.h(eyb.U6, a43Var.H0, ovbVar);
            ovbVar.setTopPadding(17);
            ovbVar.setBottomPadding(17);
            frameLayout = ovbVar;
        } else if (i == 2) {
            frameLayout = new wl5(context, 22);
        } else if (i != 3) {
            boolean z = a43Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            hb9 hb9Var = new hb9(context);
            hb9Var.setAutoRepeat(true);
            hb9Var.f(R.raw.utyan_schedule, sv7.w1, sv7.w1, null);
            hb9Var.d();
            u1Var.addView(hb9Var, j3f.t(sv7.w1, sv7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setText(z ? ii6.a0(null, null, 2131744463, new Object[0]) : ii6.a0(null, null, 2131744460, new Object[0]));
            textView.setTextSize(1, 20.0f);
            gzb.X(textView, eyb.A6, null);
            u1Var.addView(textView, j3f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            gzb.X(textView2, eyb.d5, null);
            textView2.setText(z ? ii6.a0(null, null, 2131743012, new Object[0]) : ii6.a0(null, null, 2131742887, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, j3f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new kj5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new rg9(-1, -2));
        return new of9(frameLayout);
    }
}
