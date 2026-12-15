// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vr0 extends FrameLayout {
    public final hza a;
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
        hza hzaVar = new hza(context);
        this.a = hzaVar;
        hzaVar.r = false;
        hzaVar.setTextSize(1, 14.0f);
        hzaVar.setTypeface(bm.o());
        ov7.i(hzaVar);
        addView(hzaVar, x2f.e(-2, -2, 17));
        ov7.i(hzaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, hzaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(oy3.m(keyboardButton.text, hzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        xyb.s(imageView, vxb.Jf, xr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (yqb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, x2f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        hzaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i3 = vxb.Kf;
        rxb rxbVar = this.n.a;
        int u0 = vxb.u0(i3, rxbVar);
        int u02 = vxb.u0(vxb.Lf, rxbVar);
        int u03 = vxb.u0(vxb.Jf, rxbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = vxb.p1(0.8f, vxb.u0(vxb.Ml, rxbVar));
                k = hp2.k(vxb.u0(vxb.c6, rxbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = vxb.p1(0.8f, vxb.u0(vxb.Nl, rxbVar));
                k = hp2.k(vxb.u0(vxb.c6, rxbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = vxb.p1(0.8f, vxb.u0(vxb.Ol, rxbVar));
                k = hp2.k(vxb.u0(vxb.c6, rxbVar), p1);
            }
            i = p1;
            i2 = k;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(vxb.g0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(vxb.g0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
