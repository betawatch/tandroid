// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vr0 extends FrameLayout {
    public final nza a;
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
        nza nzaVar = new nza(context);
        this.a = nzaVar;
        nzaVar.r = false;
        nzaVar.setTextSize(1, 14.0f);
        nzaVar.setTypeface(bm.o());
        uv7.i(nzaVar);
        addView(nzaVar, l3f.e(-2, -2, 17));
        uv7.i(nzaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, nzaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(ry3.m(keyboardButton.text, nzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        izb.s(imageView, gyb.Jf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (lrb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, l3f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        nzaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i3 = gyb.Kf;
        cyb cybVar = this.n.a;
        int u0 = gyb.u0(i3, cybVar);
        int u02 = gyb.u0(gyb.Lf, cybVar);
        int u03 = gyb.u0(gyb.Jf, cybVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = gyb.p1(0.8f, gyb.u0(gyb.Ml, cybVar));
                k = hp2.k(gyb.u0(gyb.c6, cybVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = gyb.p1(0.8f, gyb.u0(gyb.Nl, cybVar));
                k = hp2.k(gyb.u0(gyb.c6, cybVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = gyb.p1(0.8f, gyb.u0(gyb.Ol, cybVar));
                k = hp2.k(gyb.u0(gyb.c6, cybVar), p1);
            }
            i = p1;
            i2 = k;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(gyb.g0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(gyb.g0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
