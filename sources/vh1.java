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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vh1 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new vh1());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        Object obj = gicVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                wh1 wh1Var = (wh1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = gicVar.s;
                TLRPC.User X1 = lj7.s1(wh1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                ad0 ad0Var = new ad0((yxb) null);
                ad0Var.q(X1);
                wh1Var.c.g(X1, ad0Var);
                wh1Var.h.setText(rlc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    kj4 kj4Var = new kj4();
                    int i = cyb.dk;
                    kj4Var.f = cyb.u0(i, null);
                    kj4Var.r = i;
                    kj4Var.s = null;
                    kj4Var.n = true;
                    kj4Var.w = fc.K0(starrefprogram.commission_permille);
                    if (kj4Var.c != null) {
                        kj4Var.c = null;
                        kj4Var.a();
                    }
                    spannableStringBuilder.setSpan(kj4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) hi6.M0(2131748704, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) hi6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) hi6.G(i2 / 12, "Years", new Object[0]));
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
        boolean z3 = gicVar.s;
        yxb yxbVar = wh1Var2.b;
        View view2 = wh1Var2.e;
        ImageView imageView = wh1Var2.f;
        TLRPC.User X12 = lj7.s1(wh1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        ad0 ad0Var2 = new ad0((yxb) null);
        ad0Var2.q(X12);
        wh1Var2.c.g(X12, ad0Var2);
        TextView textView = wh1Var2.h;
        textView.setText(qy3.m(rlc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            kj4 kj4Var2 = new kj4();
            int i3 = cyb.dk;
            kj4Var2.f = cyb.u0(i3, null);
            kj4Var2.r = i3;
            kj4Var2.s = null;
            kj4Var2.n = true;
            kj4Var2.w = fc.K0(connectedbotstarref.commission_permille);
            if (kj4Var2.c != null) {
                kj4Var2.c = null;
                kj4Var2.a();
            }
            spannableStringBuilder2.setSpan(kj4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) hi6.M0(2131748704, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) hi6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) hi6.G(i4 / 12, "Years", new Object[0]));
        }
        wh1Var2.n.setText(spannableStringBuilder2);
        wh1Var2.r.setVisibility(z3 ? 0 : 8);
        wh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable H = cyb.H(bm.M(9.665f), cyb.u0(connectedbotstarref.revoked ? cyb.fk : cyb.dk, yxbVar));
        azb M = ezb.M(connectedbotstarref.revoked ? cyb.fk : cyb.dk);
        view2.setBackground(H);
        ezb.j(view2, H, M, null, yxbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        wh1Var2.s = z;
        wh1Var2.setWillNotDraw(!z);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new wh1(i, yxbVar, context);
    }
}
