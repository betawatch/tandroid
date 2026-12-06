// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zp2 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new zp2());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        aq2 aq2Var = (aq2) view;
        yp2 yp2Var = (yp2) yfcVar.H;
        TLRPC.User user = yp2Var.b;
        long j = yp2Var.a;
        xp2 xp2Var = (xp2) yfcVar.I;
        boolean z2 = yp2Var.c;
        boolean z3 = !yfcVar.j;
        int i = aq2.I;
        TextView textView = aq2Var.d;
        aq2Var.F = xp2Var;
        aq2Var.G = j;
        aq2Var.H = user.id;
        int i2 = aq2Var.b;
        TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
        aq2Var.f.setText(ai3.k(uic.t0, j));
        aq2Var.h.setText(ul.O2(fg6.a0(null, null, X1 != null ? 2131751856 : se2.V(M0) ? 2131751855 : 2131751854, ai3.t(user)), svb.Xl, null, new uc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(aq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? fg6.E(j2, ',') : ul.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = aq2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        aq2Var.y = z3;
        gf0 gf0Var = aq2Var.c;
        if (X1 != null) {
            gf0Var.g(X1, new uc0(0, X1));
        } else {
            gf0Var.g(M0, new uc0(M0));
        }
        aq2Var.e.g(user, new uc0(0, user));
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        aq2 aq2Var = new aq2(i, nvbVar, context);
        aq2Var.setLayoutParams(new qe9(-1, -2));
        aq2Var.setClickable(false);
        return aq2Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        yp2 yp2Var = (yp2) yfcVar.H;
        yp2 yp2Var2 = (yp2) yfcVar2.H;
        return yp2Var.a == yp2Var2.a && ai3.d(yp2Var.b) == ai3.d(yp2Var2.b);
    }
}
