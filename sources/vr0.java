// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vr0 extends FrameLayout {
    public final xxa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ xr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr0(xr0 xr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = xr0Var;
        this.c = keyboardButton;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.r = false;
        xxaVar.setTextSize(1, 14.0f);
        xxaVar.setTypeface(am.o());
        ru7.i(xxaVar);
        addView(xxaVar, b1f.e(-2, -2, 17));
        ru7.i(xxaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new an(keyboardButton.style.icon, xxaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(ay3.m(keyboardButton.text, xxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        hxb.s(imageView, jwb.Pf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (npb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, b1f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        xxaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int r1;
        int k;
        int M = am.M(21.0f);
        int M2 = am.M(11.0f);
        int i3 = jwb.Qf;
        ewb ewbVar = this.n.a;
        int w0 = jwb.w0(i3, ewbVar);
        int w02 = jwb.w0(jwb.Rf, ewbVar);
        int w03 = jwb.w0(jwb.Pf, ewbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                r1 = jwb.r1(0.8f, jwb.w0(jwb.Sl, ewbVar));
                k = vo2.k(jwb.w0(jwb.i6, ewbVar), r1);
            } else if (keyboardButtonStyle.bg_danger) {
                r1 = jwb.r1(0.8f, jwb.w0(jwb.Tl, ewbVar));
                k = vo2.k(jwb.w0(jwb.i6, ewbVar), r1);
            } else if (keyboardButtonStyle.bg_success) {
                r1 = jwb.r1(0.8f, jwb.w0(jwb.Ul, ewbVar));
                k = vo2.k(jwb.w0(jwb.i6, ewbVar), r1);
            }
            i = r1;
            i2 = k;
            w03 = -1;
            this.b.setColorFilter(w03);
            this.a.setTextColor(w03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(jwb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = w0;
        i2 = w02;
        this.b.setColorFilter(w03);
        this.a.setTextColor(w03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(jwb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
