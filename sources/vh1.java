// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vh1 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new vh1());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        Object obj = kicVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                wh1 wh1Var = (wh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = kicVar.s;
                TLRPC.User X1 = oj7.s1(wh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                ad0 ad0Var = new ad0((cyb) null);
                ad0Var.q(X1);
                wh1Var.c.g(X1, ad0Var);
                wh1Var.h.setText(wlc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    lj4 lj4Var = new lj4();
                    int i = gyb.dk;
                    lj4Var.f = gyb.u0(i, null);
                    lj4Var.r = i;
                    lj4Var.s = null;
                    lj4Var.n = true;
                    lj4Var.w = fc.K0(starrefprogram.commission_permille);
                    if (lj4Var.c != null) {
                        lj4Var.c = null;
                        lj4Var.a();
                    }
                    spannableStringBuilder.setSpan(lj4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131748704, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) ki6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) ki6.G(i2 / 12, "Years", new Object[0]));
                }
                wh1Var.n.setText(spannableStringBuilder);
                wh1Var.r.setVisibility(z2 ? 0 : 8);
                wh1Var.d.setVisibility(8);
                wh1Var.f.setVisibility(8);
                wh1Var.e.setVisibility(8);
                wh1Var.s = z;
                wh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        wh1 wh1Var2 = (wh1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = kicVar.s;
        cyb cybVar = wh1Var2.b;
        View view2 = wh1Var2.e;
        ImageView imageView = wh1Var2.f;
        TLRPC.User X12 = oj7.s1(wh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        ad0 ad0Var2 = new ad0((cyb) null);
        ad0Var2.q(X12);
        wh1Var2.c.g(X12, ad0Var2);
        TextView textView = wh1Var2.h;
        textView.setText(ry3.m(wlc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            lj4 lj4Var2 = new lj4();
            int i3 = gyb.dk;
            lj4Var2.f = gyb.u0(i3, null);
            lj4Var2.r = i3;
            lj4Var2.s = null;
            lj4Var2.n = true;
            lj4Var2.w = fc.K0(connectedbotstarref.commission_permille);
            if (lj4Var2.c != null) {
                lj4Var2.c = null;
                lj4Var2.a();
            }
            spannableStringBuilder2.setSpan(lj4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131748704, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) ki6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) ki6.G(i4 / 12, "Years", new Object[0]));
        }
        wh1Var2.n.setText(spannableStringBuilder2);
        wh1Var2.r.setVisibility(z3 ? 0 : 8);
        wh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable H = gyb.H(bm.M(9.665f), gyb.u0(connectedbotstarref.revoked ? gyb.fk : gyb.dk, cybVar));
        ezb M = izb.M(connectedbotstarref.revoked ? gyb.fk : gyb.dk);
        view2.setBackground(H);
        izb.j(view2, H, M, null, cybVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        wh1Var2.s = z;
        wh1Var2.setWillNotDraw(!z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new wh1(i, cybVar, context);
    }
}
