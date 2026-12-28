// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yaa extends gh0 {
    public final ji2 s;
    public t8d w;
    public final TextPaint x;
    public final i7a y;

    public yaa(Context context, wie wieVar) {
        super(context, wieVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new i7a(this, (byte) 4);
        textPaint.setTextSize(nm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.s = ji2Var;
        ji2Var.b(aje.v5, aje.d7, aje.w5);
        ji2Var.setDrawUnchecked(true);
        ji2Var.setDrawBackgroundAsArc(10);
        addView(ji2Var);
        ji2Var.a(false, false);
        ji2Var.setLayoutParams(nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override // gh0
    public final int a() {
        return 22;
    }

    @Override // gh0
    public final boolean b() {
        return true;
    }

    @Override // gh0
    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.s;
        if (ji2Var.getVisibility() == 0) {
            ji2Var.a(z, z2);
        }
    }

    @Override // gh0
    public final void d() {
        boolean z = ki6.a0;
        this.d.setLayoutParams(nqh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 52.0f, 0.0f, z ? 52.0f : 20.0f, 0.0f));
        boolean z2 = ki6.a0;
        this.e.setLayoutParams(nqh.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 52.0f, 0.0f, z2 ? 52.0f : 20.0f, 0.0f));
        boolean z3 = ki6.a0;
        this.f.setLayoutParams(nqh.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    public final void f() {
        t8d t8dVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = nz3.p(ki6.E0(t8dVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new xaa(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new xaa(34), 0, 1, 0);
        }
        String i0 = ki6.i0(2131750439, t8dVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = t8dVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public t8d getCountry() {
        return this.w;
    }

    @Override // gh0
    public int getFullHeight() {
        return 44;
    }
}
