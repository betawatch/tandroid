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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xg1 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new xg1());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        Object obj = fdcVar.H;
        if (!(obj instanceof TL_payments.connectedBotStarRef)) {
            if (obj instanceof TL_payments.starRefProgram) {
                yg1 yg1Var = (yg1) view;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj;
                boolean z2 = fdcVar.s;
                TLRPC.User X1 = fg7.s1(yg1Var.a).X1(Long.valueOf(starrefprogram.bot_id));
                bc0 bc0Var = new bc0((ysb) null);
                bc0Var.q(X1);
                yg1Var.c.g(X1, bc0Var);
                yg1Var.h.setText(ogc.r(X1));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (starrefprogram.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    kh4 kh4Var = new kh4();
                    int i = ctb.lk;
                    kh4Var.f = ctb.v0(i, null);
                    kh4Var.r = i;
                    kh4Var.s = null;
                    kh4Var.n = true;
                    kh4Var.w = bc.I0(starrefprogram.commission_permille);
                    if (kh4Var.c != null) {
                        kh4Var.c = null;
                        kh4Var.a();
                    }
                    spannableStringBuilder.setSpan(kh4Var, 1, 2, 33);
                }
                int i2 = starrefprogram.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131748732, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) ve6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) ve6.G(i2 / 12, "Years", new Object[0]));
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
        boolean z3 = fdcVar.s;
        ysb ysbVar = yg1Var2.b;
        View view2 = yg1Var2.e;
        ImageView imageView = yg1Var2.f;
        TLRPC.User X12 = fg7.s1(yg1Var2.a).X1(Long.valueOf(connectedbotstarref.bot_id));
        bc0 bc0Var2 = new bc0((ysb) null);
        bc0Var2.q(X12);
        yg1Var2.c.g(X12, bc0Var2);
        TextView textView = yg1Var2.h;
        textView.setText(zw3.m(ogc.r(X12), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (connectedbotstarref.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            kh4 kh4Var2 = new kh4();
            int i3 = ctb.lk;
            kh4Var2.f = ctb.v0(i3, null);
            kh4Var2.r = i3;
            kh4Var2.s = null;
            kh4Var2.n = true;
            kh4Var2.w = bc.I0(connectedbotstarref.commission_permille);
            if (kh4Var2.c != null) {
                kh4Var2.c = null;
                kh4Var2.a();
            }
            spannableStringBuilder2.setSpan(kh4Var2, 1, 2, 33);
        }
        int i4 = connectedbotstarref.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) ve6.M0(2131748732, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) ve6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) ve6.G(i4 / 12, "Years", new Object[0]));
        }
        yg1Var2.n.setText(spannableStringBuilder2);
        yg1Var2.r.setVisibility(z3 ? 0 : 8);
        yg1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable K = ctb.K(gl.M(9.665f), ctb.v0(connectedbotstarref.revoked ? ctb.nk : ctb.lk, ysbVar));
        wtb M = aub.M(connectedbotstarref.revoked ? ctb.nk : ctb.lk);
        view2.setBackground(K);
        aub.j(view2, K, M, null, ysbVar);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(connectedbotstarref.revoked ? 0.8f : 0.6f);
        yg1Var2.s = z;
        yg1Var2.setWillNotDraw(!z);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new yg1(i, ysbVar, context);
    }
}
