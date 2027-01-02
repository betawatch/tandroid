// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wr0 extends FrameLayout {
    public final coa a;
    public final ImageView b;
    public final q7c c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ yr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr0(yr0 yr0Var, Context context, q7c q7cVar) {
        super(context);
        this.n = yr0Var;
        this.c = q7cVar;
        coa coaVar = new coa(context);
        this.a = coaVar;
        coaVar.r = false;
        coaVar.setTextSize(1, 14.0f);
        coaVar.setTypeface(pm.o());
        jq7.i(coaVar);
        addView(coaVar, f2i.e(-2, -2, 17));
        jq7.i(coaVar);
        setTag(q7cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        s7c s7cVar = q7cVar.style;
        if (s7cVar != null && s7cVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new pn(q7cVar.style.icon, coaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(lw3.m(q7cVar.text, coaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        fwe.s(imageView, eve.Jf, yr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (ovd.c(q7cVar)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, f2i.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        coaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int q1;
        int l;
        int M = pm.M(21.0f);
        int M2 = pm.M(11.0f);
        int i3 = eve.Kf;
        ave aveVar = this.n.a;
        int u0 = eve.u0(i3, aveVar);
        int u02 = eve.u0(eve.Lf, aveVar);
        int u03 = eve.u0(eve.Jf, aveVar);
        s7c s7cVar = this.c.style;
        if (s7cVar != null) {
            if (s7cVar.bg_primary) {
                q1 = eve.q1(0.8f, eve.u0(eve.Ml, aveVar));
                l = im2.l(eve.u0(eve.c6, aveVar), q1);
            } else if (s7cVar.bg_danger) {
                q1 = eve.q1(0.8f, eve.u0(eve.Nl, aveVar));
                l = im2.l(eve.u0(eve.c6, aveVar), q1);
            } else if (s7cVar.bg_success) {
                q1 = eve.q1(0.8f, eve.u0(eve.Ol, aveVar));
                l = im2.l(eve.u0(eve.c6, aveVar), q1);
            }
            i = q1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(eve.h0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(eve.h0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
