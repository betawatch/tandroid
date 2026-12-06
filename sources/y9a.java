// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y9a extends lg0 {
    public final ii2 s;
    public TLRPC.TL_help_country w;
    public final TextPaint x;
    public final lx9 y;

    public y9a(Context context, nvb nvbVar) {
        super(context, nvbVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new lx9(this, (byte) 18);
        textPaint.setTextSize(ul.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.s = ii2Var;
        ii2Var.b(svb.B5, svb.j7, svb.C5);
        ii2Var.setDrawUnchecked(true);
        ii2Var.setDrawBackgroundAsArc(10);
        addView(ii2Var);
        ii2Var.a(false, false);
        ii2Var.setLayoutParams(n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // lg0
    public final int a() {
        return 22;
    }

    @Override // lg0
    public final boolean b() {
        return true;
    }

    @Override // lg0
    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.s;
        if (ii2Var.getVisibility() == 0) {
            ii2Var.a(z, z2);
        }
    }

    @Override // lg0
    public final void d() {
        boolean z = fg6.a0;
        this.d.setLayoutParams(n0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = fg6.a0;
        this.e.setLayoutParams(n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = fg6.a0;
        this.f.setLayoutParams(n0f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        TLRPC.TL_help_country tL_help_country = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence o = yx3.o(fg6.E0(tL_help_country.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (o != null) {
            spannableStringBuilder.append(o).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new x9a(16), o.length(), o.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new x9a(34), 0, 1, 0);
        }
        String i0 = fg6.i0(2131750474, tL_help_country.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = tL_help_country.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public TLRPC.TL_help_country getCountry() {
        return this.w;
    }

    @Override // lg0
    public int getFullHeight() {
        return 44;
    }
}
