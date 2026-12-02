// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xq0 extends FrameLayout {
    public final sua a;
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
        sua suaVar = new sua(context);
        this.a = suaVar;
        suaVar.r = false;
        suaVar.setTextSize(1, 14.0f);
        suaVar.setTypeface(gl.o());
        or7.i(suaVar);
        addView(suaVar, vxe.e(-2, -2, 17));
        or7.i(suaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new gm(keyboardButton.style.icon, suaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(yw3.m(keyboardButton.text, suaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        cub.s(imageView, etb.Pf, zq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (hmb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, vxe.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        suaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = gl.M(21.0f);
        int M2 = gl.M(11.0f);
        int i3 = etb.Qf;
        atb atbVar = this.n.a;
        int v0 = etb.v0(i3, atbVar);
        int v02 = etb.v0(etb.Rf, atbVar);
        int v03 = etb.v0(etb.Pf, atbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = etb.p1(0.8f, etb.v0(etb.Ul, atbVar));
                k = yn2.k(etb.v0(etb.i6, atbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = etb.p1(0.8f, etb.v0(etb.Vl, atbVar));
                k = yn2.k(etb.v0(etb.i6, atbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = etb.p1(0.8f, etb.v0(etb.Wl, atbVar));
                k = yn2.k(etb.v0(etb.i6, atbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(etb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(etb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
