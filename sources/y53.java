// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y53 extends no9 {
    public final /* synthetic */ z53 c;

    public y53(z53 z53Var) {
        this.c = z53Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 3;
    }

    @Override // to9
    public final int b() {
        z53 z53Var = this.c;
        return z53Var.T1 ? z53Var.S1.size() + 3 : z53Var.U1 ? 2 : 1;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLObject O0;
        String str;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((xod) view).setText(an.J2(an.S2(qo6.M0(2131742875, null), ord.F6, 0, new xc2(this, (byte) 23), null), true, an.M(1.0f), an.M(1.0f)));
                    return;
                }
                return;
            } else {
                or5 or5Var = (or5) view;
                or5Var.setTextSize(15.0f);
                or5Var.setPadding(0, 0, 0, an.M(2.0f));
                or5Var.setText(qo6.M0(2131742888, null).replace(":", ""));
                return;
            }
        }
        z53 z53Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) z53Var.S1.get(i - 3);
        long F1 = vh7.F1(peer);
        int i3 = z53Var.a;
        if (F1 > 0) {
            O0 = kq7.w1(i3).b2(Long.valueOf(F1));
            str = qo6.M0(2131742794, null);
        } else {
            O0 = kq7.w1(i3).O0(Long.valueOf(-F1));
            str = null;
        }
        dp5 dp5Var = (dp5) view;
        dp5Var.e(O0, null, str, i != b() - 1);
        dp5Var.c(peer == z53Var.X1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        z53 z53Var = this.c;
        if (i == 1) {
            xod xodVar = new xod(context);
            qsd.h(ord.U6, z53Var.K0, xodVar);
            xodVar.setTopPadding(17);
            xodVar.setBottomPadding(17);
            frameLayout = xodVar;
        } else if (i == 2) {
            frameLayout = new or5(context, 22);
        } else if (i != 3) {
            boolean z = z53Var.V1;
            ?? t1Var = new t1((byte) 5, context, false);
            t1Var.setOrientation(1);
            tj9 tj9Var = new tj9(context);
            tj9Var.setAutoRepeat(true);
            tj9Var.f(R.raw.utyan_schedule, e38.w1, e38.w1, null);
            tj9Var.d();
            t1Var.addView(tj9Var, tzg.t(e38.w1, e38.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(an.o());
            textView.setText(z ? qo6.a0(null, null, 2131744356, new Object[0]) : qo6.a0(null, null, 2131744353, new Object[0]));
            textView.setTextSize(1, 20.0f);
            qsd.X(textView, ord.A6, null);
            t1Var.addView(textView, tzg.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            qsd.X(textView2, ord.d5, null);
            textView2.setText(z ? qo6.a0(null, null, 2131742903, new Object[0]) : qo6.a0(null, null, 2131742778, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            t1Var.addView(textView2, tzg.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = t1Var;
        } else {
            frameLayout = new dp5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new bp9(-1, -2));
        return new yn9(frameLayout);
    }
}
