// default package

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x2b extends h61 {
    public final iwb Q;
    public String R;
    public int S;

    public x2b(Context context, iwb iwbVar) {
        super(context);
        this.Q = iwbVar;
        lxb.X(this, nwb.G6, iwbVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, a0b a0bVar) {
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(fc.J0(i), a0bVar != null ? new qz8(this, a0bVar, i, (byte) 16) : null, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
