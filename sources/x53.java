// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x53 extends on9 {
    public final /* synthetic */ y53 c;

    public x53(y53 y53Var) {
        this.c = y53Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 3;
    }

    @Override // un9
    public final int b() {
        y53 y53Var = this.c;
        return y53Var.T1 ? y53Var.S1.size() + 3 : y53Var.U1 ? 2 : 1;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLObject O0;
        String str;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((ond) view).setText(an.J2(an.S2(oo6.M0(2131742875, null), fqd.F6, 0, new wc2(this, (byte) 23), null), true, an.M(1.0f), an.M(1.0f)));
                    return;
                }
                return;
            } else {
                mr5 mr5Var = (mr5) view;
                mr5Var.setTextSize(15.0f);
                mr5Var.setPadding(0, 0, 0, an.M(2.0f));
                mr5Var.setText(oo6.M0(2131742888, null).replace(":", ""));
                return;
            }
        }
        y53 y53Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) y53Var.S1.get(i - 3);
        long F1 = hh7.F1(peer);
        int i3 = y53Var.a;
        if (F1 > 0) {
            O0 = wp7.w1(i3).b2(Long.valueOf(F1));
            str = oo6.M0(2131742794, null);
        } else {
            O0 = wp7.w1(i3).O0(Long.valueOf(-F1));
            str = null;
        }
        bp5 bp5Var = (bp5) view;
        bp5Var.e(O0, null, str, i != b() - 1);
        bp5Var.c(peer == y53Var.X1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        y53 y53Var = this.c;
        if (i == 1) {
            ond ondVar = new ond(context);
            hrd.h(fqd.U6, y53Var.K0, ondVar);
            ondVar.setTopPadding(17);
            ondVar.setBottomPadding(17);
            frameLayout = ondVar;
        } else if (i == 2) {
            frameLayout = new mr5(context, 22);
        } else if (i != 3) {
            boolean z = y53Var.V1;
            ?? t1Var = new t1((byte) 5, context, false);
            t1Var.setOrientation(1);
            ti9 ti9Var = new ti9(context);
            ti9Var.setAutoRepeat(true);
            ti9Var.f(R.raw.utyan_schedule, q28.w1, q28.w1, null);
            ti9Var.d();
            t1Var.addView(ti9Var, hyg.t(q28.w1, q28.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(an.o());
            textView.setText(z ? oo6.a0(null, null, 2131744356, new Object[0]) : oo6.a0(null, null, 2131744353, new Object[0]));
            textView.setTextSize(1, 20.0f);
            hrd.X(textView, fqd.A6, null);
            t1Var.addView(textView, hyg.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            hrd.X(textView2, fqd.d5, null);
            textView2.setText(z ? oo6.a0(null, null, 2131742903, new Object[0]) : oo6.a0(null, null, 2131742778, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            t1Var.addView(textView2, hyg.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = t1Var;
        } else {
            frameLayout = new bp5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new co9(-1, -2));
        return new zm9(frameLayout);
    }
}
