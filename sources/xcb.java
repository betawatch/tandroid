// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xcb extends u71 {
    public final bqd T;
    public String U;
    public int V;

    public xcb(Context context, bqd bqdVar) {
        super(context);
        this.T = bqdVar;
        hrd.X(this, fqd.A6, bqdVar);
        setTextSize(1, 14.0f);
        setPadding(0, an.M(4.0f), 0, an.M(4.0f));
    }

    public final void f(String str, int i, u9b u9bVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) v71.b(fc.R0(i), u9bVar != null ? new q79(this, u9bVar, i, (byte) 18) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
