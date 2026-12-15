// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wba extends qg0 {
    public final yi2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final du9 y;

    public wba(Context context, cyb cybVar) {
        super(context, cybVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new du9(this, (byte) 26);
        textPaint.setTextSize(bm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        yi2 yi2Var = new yi2(21, cybVar, context);
        this.s = yi2Var;
        yi2Var.b(gyb.v5, gyb.d7, gyb.w5);
        yi2Var.setDrawUnchecked(true);
        yi2Var.setDrawBackgroundAsArc(10);
        addView(yi2Var);
        yi2Var.a(false, false);
        yi2Var.setLayoutParams(l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // qg0
    public final int a() {
        return 22;
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    @Override // qg0
    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.s;
        if (yi2Var.getVisibility() == 0) {
            yi2Var.a(z, z2);
        }
    }

    @Override // qg0
    public final void d() {
        boolean z = ki6.a0;
        this.d.setLayoutParams(l3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = ki6.a0;
        this.e.setLayoutParams(l3f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = ki6.a0;
        this.f.setLayoutParams(l3f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = ry3.p(ki6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new vba(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new vba(34), 0, 1, 0);
        }
        String i0 = ki6.i0(2131750475, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // qg0
    public int getFullHeight() {
        return 44;
    }
}
