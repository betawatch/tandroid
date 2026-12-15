// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vr0 extends FrameLayout {
    public final kza a;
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
        kza kzaVar = new kza(context);
        this.a = kzaVar;
        kzaVar.r = false;
        kzaVar.setTextSize(1, 14.0f);
        kzaVar.setTypeface(bm.o());
        rv7.i(kzaVar);
        addView(kzaVar, h3f.e(-2, -2, 17));
        rv7.i(kzaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, kzaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(qy3.m(keyboardButton.text, kzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        ezb.s(imageView, cyb.Jf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (frb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, h3f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        kzaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i3 = cyb.Kf;
        yxb yxbVar = this.n.a;
        int u0 = cyb.u0(i3, yxbVar);
        int u02 = cyb.u0(cyb.Lf, yxbVar);
        int u03 = cyb.u0(cyb.Jf, yxbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = cyb.p1(0.8f, cyb.u0(cyb.Ml, yxbVar));
                k = hp2.k(cyb.u0(cyb.c6, yxbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = cyb.p1(0.8f, cyb.u0(cyb.Nl, yxbVar));
                k = hp2.k(cyb.u0(cyb.c6, yxbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = cyb.p1(0.8f, cyb.u0(cyb.Ol, yxbVar));
                k = hp2.k(cyb.u0(cyb.c6, yxbVar), p1);
            }
            i = p1;
            i2 = k;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(cyb.g0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(cyb.g0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
