// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wdb extends v71 {
    public final krd T;
    public String U;
    public int V;

    public wdb(Context context, krd krdVar) {
        super(context);
        this.T = krdVar;
        qsd.X(this, ord.A6, krdVar);
        setTextSize(1, 14.0f);
        setPadding(0, an.M(4.0f), 0, an.M(4.0f));
    }

    public final void f(String str, int i, tab tabVar) {
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) w71.b(fc.R0(i), tabVar != null ? new p89(this, tabVar, i, (byte) 18) : null, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
