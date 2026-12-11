// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vr4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final bvb c;
    public final boolean d;

    public vr4(vr4 vr4Var, boolean z) {
        super(vr4Var.a);
        this.a = vr4Var.a;
        this.b = vr4Var.b;
        this.c = vr4Var.c;
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static CharSequence a(CharSequence charSequence, boolean z) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            vr4[] vr4VarArr = (vr4[]) spanned.getSpans(0, spanned.length(), vr4.class);
            int length = vr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                vr4 vr4Var = vr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = vr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (vr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(vr4Var);
                    int spanEnd = r4.getSpanEnd(vr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? jh6.A(vr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : vr4Var.a;
                        r4.removeSpan(vr4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new vr4(vr4Var, z), spanStart, A.length() + spanStart, 33);
                    }
                }
                i++;
                r4 = r4;
            }
        }
        return charSequence;
    }

    public static CharSequence b(SpannableStringBuilder spannableStringBuilder) {
        return a(spannableStringBuilder, false);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        bvb bvbVar = this.c;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public vr4(String str, bvb bvbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = bvbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
