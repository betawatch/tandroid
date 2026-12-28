// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class wh1 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new wh1());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        Object obj = d3fVar.H;
        if (!(obj instanceof qxb)) {
            if (obj instanceof kqc) {
                xh1 xh1Var = (xh1) view;
                kqc kqcVar = (kqc) obj;
                boolean z2 = d3fVar.s;
                qzc b2 = gj7.w1(xh1Var.a).b2(Long.valueOf(kqcVar.bot_id));
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.p(b2);
                xh1Var.c.g(b2, sd0Var);
                xh1Var.h.setText(n6f.r(b2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (kqcVar.commission_permille > 0) {
                    spannableStringBuilder.append((CharSequence) " d");
                    fk4 fk4Var = new fk4();
                    int i = aje.dk;
                    fk4Var.f = aje.u0(i, null);
                    fk4Var.r = i;
                    fk4Var.s = null;
                    fk4Var.n = true;
                    fk4Var.w = dc.R0(kqcVar.commission_permille);
                    if (fk4Var.c != null) {
                        fk4Var.c = null;
                        fk4Var.a();
                    }
                    spannableStringBuilder.setSpan(fk4Var, 1, 2, 33);
                }
                int i2 = kqcVar.duration_months;
                if (i2 == 0) {
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131748625, null));
                } else if (i2 < 12 || i2 % 12 != 0) {
                    spannableStringBuilder.append((CharSequence) ki6.G(i2, "Months", new Object[0]));
                } else {
                    spannableStringBuilder.append((CharSequence) ki6.G(i2 / 12, "Years", new Object[0]));
                }
                xh1Var.n.setText(spannableStringBuilder);
                xh1Var.r.setVisibility(z2 ? 0 : 8);
                xh1Var.d.setVisibility(8);
                xh1Var.f.setVisibility(8);
                xh1Var.e.setVisibility(8);
                xh1Var.s = z;
                xh1Var.setWillNotDraw(!z);
                return;
            }
            return;
        }
        xh1 xh1Var2 = (xh1) view;
        qxb qxbVar = (qxb) obj;
        boolean z3 = d3fVar.s;
        wie wieVar = xh1Var2.b;
        View view2 = xh1Var2.e;
        ImageView imageView = xh1Var2.f;
        qzc b22 = gj7.w1(xh1Var2.a).b2(Long.valueOf(qxbVar.bot_id));
        sd0 sd0Var2 = new sd0((wie) null);
        sd0Var2.p(b22);
        xh1Var2.c.g(b22, sd0Var2);
        TextView textView = xh1Var2.h;
        textView.setText(nz3.m(n6f.r(b22), textView.getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (qxbVar.commission_permille > 0) {
            spannableStringBuilder2.append((CharSequence) " d");
            fk4 fk4Var2 = new fk4();
            int i3 = aje.dk;
            fk4Var2.f = aje.u0(i3, null);
            fk4Var2.r = i3;
            fk4Var2.s = null;
            fk4Var2.n = true;
            fk4Var2.w = dc.R0(qxbVar.commission_permille);
            if (fk4Var2.c != null) {
                fk4Var2.c = null;
                fk4Var2.a();
            }
            spannableStringBuilder2.setSpan(fk4Var2, 1, 2, 33);
        }
        int i4 = qxbVar.duration_months;
        if (i4 == 0) {
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131748625, null));
        } else if (i4 < 12 || i4 % 12 != 0) {
            spannableStringBuilder2.append((CharSequence) ki6.G(i4, "Months", new Object[0]));
        } else {
            spannableStringBuilder2.append((CharSequence) ki6.G(i4 / 12, "Years", new Object[0]));
        }
        xh1Var2.n.setText(spannableStringBuilder2);
        xh1Var2.r.setVisibility(z3 ? 0 : 8);
        xh1Var2.d.setVisibility(0);
        imageView.setVisibility(0);
        view2.setVisibility(0);
        ShapeDrawable I = aje.I(nm.M(9.665f), aje.u0(qxbVar.revoked ? aje.fk : aje.dk, wieVar));
        yje M = cke.M(qxbVar.revoked ? aje.fk : aje.dk);
        view2.setBackground(I);
        cke.j(view2, I, M, null, wieVar);
        imageView.setImageResource(qxbVar.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(qxbVar.revoked ? 0.8f : 0.6f);
        imageView.setScaleY(qxbVar.revoked ? 0.8f : 0.6f);
        xh1Var2.s = z;
        xh1Var2.setWillNotDraw(!z);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new xh1(i, wieVar, context);
    }
}
