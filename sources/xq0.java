// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xq0 extends FrameLayout {
    public final rua a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ zq0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq0(zq0 zq0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = zq0Var;
        this.c = keyboardButton;
        rua ruaVar = new rua(context);
        this.a = ruaVar;
        ruaVar.r = false;
        ruaVar.setTextSize(1, 14.0f);
        ruaVar.setTypeface(gl.o());
        nr7.i(ruaVar);
        addView(ruaVar, uxe.e(-2, -2, 17));
        nr7.i(ruaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new gm(keyboardButton.style.icon, ruaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(zw3.m(keyboardButton.text, ruaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        aub.s(imageView, ctb.Pf, zq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (gmb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, uxe.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ruaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = gl.M(21.0f);
        int M2 = gl.M(11.0f);
        int i3 = ctb.Qf;
        ysb ysbVar = this.n.a;
        int v0 = ctb.v0(i3, ysbVar);
        int v02 = ctb.v0(ctb.Rf, ysbVar);
        int v03 = ctb.v0(ctb.Pf, ysbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = ctb.p1(0.8f, ctb.v0(ctb.Ul, ysbVar));
                k = yn2.k(ctb.v0(ctb.i6, ysbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = ctb.p1(0.8f, ctb.v0(ctb.Vl, ysbVar));
                k = yn2.k(ctb.v0(ctb.i6, ysbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = ctb.p1(0.8f, ctb.v0(ctb.Wl, ysbVar));
                k = yn2.k(ctb.v0(ctb.i6, ysbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(ctb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(ctb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
