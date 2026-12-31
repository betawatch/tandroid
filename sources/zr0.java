// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zr0 extends FrameLayout {
    public final ysa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ bs0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr0(bs0 bs0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = bs0Var;
        this.c = keyboardButton;
        ysa ysaVar = new ysa(context);
        this.a = ysaVar;
        ysaVar.r = false;
        ysaVar.setTextSize(1, 14.0f);
        ysaVar.setTypeface(pm.o());
        ws7.i(ysaVar);
        addView(ysaVar, g2i.e(-2, -2, 17));
        ws7.i(ysaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        h9c h9cVar = keyboardButton.style;
        if (h9cVar != null && h9cVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new pn(keyboardButton.style.icon, ysaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(wx3.m(keyboardButton.text, ysaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        bwe.s(imageView, ave.Jf, bs0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (jvd.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, g2i.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ysaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int q1;
        int l;
        int M = pm.M(21.0f);
        int M2 = pm.M(11.0f);
        int i3 = ave.Kf;
        wue wueVar = this.n.a;
        int u0 = ave.u0(i3, wueVar);
        int u02 = ave.u0(ave.Lf, wueVar);
        int u03 = ave.u0(ave.Jf, wueVar);
        h9c h9cVar = this.c.style;
        if (h9cVar != null) {
            if (h9cVar.bg_primary) {
                q1 = ave.q1(0.8f, ave.u0(ave.Ml, wueVar));
                l = en2.l(ave.u0(ave.c6, wueVar), q1);
            } else if (h9cVar.bg_danger) {
                q1 = ave.q1(0.8f, ave.u0(ave.Nl, wueVar));
                l = en2.l(ave.u0(ave.c6, wueVar), q1);
            } else if (h9cVar.bg_success) {
                q1 = ave.q1(0.8f, ave.u0(ave.Ol, wueVar));
                l = en2.l(ave.u0(ave.c6, wueVar), q1);
            }
            i = q1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(ave.h0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(ave.h0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
