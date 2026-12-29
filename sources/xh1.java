// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xh1 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new xh1());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        Object obj = v6fVar.H;
        if (!(obj instanceof yzb)) {
            if (obj instanceof ctc) {
                yh1 yh1Var = (yh1) view;
                ctc ctcVar = (ctc) obj;
                boolean z2 = v6fVar.s;
                k2d b2 = mk7.w1(yh1Var.a).b2(Long.valueOf(ctcVar.bot_id));
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.p(b2);
                yh1Var.c.g(b2, sd0Var);
                yh1Var.h.setText(faf.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (ctcVar.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    gk4 gk4Var = new gk4();
                    int i = yle.dk;
                    gk4Var.f = yle.u0(i, null);
                    gk4Var.r = i;
                    gk4Var.s = null;
                    gk4Var.n = true;
                    gk4Var.w = dc.R0(ctcVar.commission_permille);
                    if (gk4Var.c != null) {
                        gk4Var.c = null;
                        gk4Var.a();
                    }
                    spannableStringBuilder.setSpan(gk4Var, 1, 2, 33);
                }
                int i2 = ctcVar.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131748622, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) fj6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) fj6.G(i2 / 12, "Years", new Object[0]));
                }
                yh1Var.n.setText(spannableStringBuilder);
                yh1Var.r.setVisibility(z2 ? 0 : 8);
                yh1Var.d.setVisibility(8);
                yh1Var.f.setVisibility(8);
                yh1Var.e.setVisibility(8);
                yh1Var.s = z;
                yh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        yh1 yh1Var2 = (yh1) view;
        yzb yzbVar = (yzb) obj;
        boolean z3 = v6fVar.s;
        ule uleVar = yh1Var2.b;
        View view2 = yh1Var2.e;
        ImageView imageView = yh1Var2.f;
        k2d b22 = mk7.w1(yh1Var2.a).b2(Long.valueOf(yzbVar.bot_id));
        sd0 sd0Var2 = new sd0((ule) null);
        sd0Var2.p(b22);
        yh1Var2.c.g(b22, sd0Var2);
        TextView textView = yh1Var2.h;
        textView.setText(oz3.m(faf.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (yzbVar.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            gk4 gk4Var2 = new gk4();
            int i3 = yle.dk;
            gk4Var2.f = yle.u0(i3, null);
            gk4Var2.r = i3;
            gk4Var2.s = null;
            gk4Var2.n = true;
            gk4Var2.w = dc.R0(yzbVar.commission_permille);
            if (gk4Var2.c != null) {
                gk4Var2.c = null;
                gk4Var2.a();
            }
            spannableStringBuilder2.setSpan(gk4Var2, 1, 2, 33);
        }
        int i4 = yzbVar.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131748622, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) fj6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) fj6.G(i4 / 12, "Years", new Object[0]));
        }
        yh1Var2.n.setText(spannableStringBuilder2);
        yh1Var2.r.setVisibility(z3 ? 0 : 8);
        yh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = yle.I(nm.M(9.665f), yle.u0(yzbVar.revoked ? yle.fk : yle.dk, uleVar));
        wme M = ane.M(yzbVar.revoked ? yle.fk : yle.dk);
        view2.setBackground(I);
        ane.j(view2, I, M, null, uleVar);
        imageView.setImageResource(yzbVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(yzbVar.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(yzbVar.revoked ? 0.8f : 0.6f);
        yh1Var2.s = z;
        yh1Var2.setWillNotDraw(!z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new yh1(i, uleVar, context);
    }
}
