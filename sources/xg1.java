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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xg1 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new xg1());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        Object obj = hdcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                yg1 yg1Var = (yg1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = hdcVar.s;
                TLRPC.User X1 = fg7.s1(yg1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                bc0 bc0Var = new bc0((atb) null);
                bc0Var.q(X1);
                yg1Var.c.g(X1, bc0Var);
                yg1Var.h.setText(rgc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    jh4 jh4Var = new jh4();
                    int i = etb.lk;
                    jh4Var.f = etb.v0(i, null);
                    jh4Var.r = i;
                    jh4Var.s = null;
                    jh4Var.n = true;
                    jh4Var.w = bc.J0(starrefprogram.commission_permille);
                    if (jh4Var.c != null) {
                        jh4Var.c = null;
                        jh4Var.a();
                    }
                    spannableStringBuilder.setSpan(jh4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) ue6.M0(2131748732, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) ue6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) ue6.G(i2 / 12, "Years", new Object[0]));
                }
                yg1Var.n.setText(spannableStringBuilder);
                yg1Var.r.setVisibility(z2 ? 0 : 8);
                yg1Var.d.setVisibility(8);
                yg1Var.f.setVisibility(8);
                yg1Var.e.setVisibility(8);
                yg1Var.s = z;
                yg1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        yg1 yg1Var2 = (yg1) view;
        TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
        boolean z3 = hdcVar.s;
        atb atbVar = yg1Var2.b;
        View view2 = yg1Var2.e;
        ImageView imageView = yg1Var2.f;
        TLRPC.User X12 = fg7.s1(yg1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        bc0 bc0Var2 = new bc0((atb) null);
        bc0Var2.q(X12);
        yg1Var2.c.g(X12, bc0Var2);
        TextView textView = yg1Var2.h;
        textView.setText(yw3.m(rgc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            jh4 jh4Var2 = new jh4();
            int i3 = etb.lk;
            jh4Var2.f = etb.v0(i3, null);
            jh4Var2.r = i3;
            jh4Var2.s = null;
            jh4Var2.n = true;
            jh4Var2.w = bc.J0(connectedbotstarref.commission_permille);
            if (jh4Var2.c != null) {
                jh4Var2.c = null;
                jh4Var2.a();
            }
            spannableStringBuilder2.setSpan(jh4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) ue6.M0(2131748732, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) ue6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) ue6.G(i4 / 12, "Years", new Object[0]));
        }
        yg1Var2.n.setText(spannableStringBuilder2);
        yg1Var2.r.setVisibility(z3 ? 0 : 8);
        yg1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = etb.K(gl.M(9.665f), etb.v0(connectedbotstarref.revoked ? etb.nk : etb.lk, atbVar));
        ytb M = cub.M(connectedbotstarref.revoked ? etb.nk : etb.lk);
        view2.setBackground(K);
        cub.j(view2, K, M, null, atbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        yg1Var2.s = z;
        yg1Var2.setWillNotDraw(!z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new yg1(i, atbVar, context);
    }
}
