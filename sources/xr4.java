// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xr4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final fvb c;
    public final boolean d;

    public xr4(xr4 xr4Var, boolean z) {
        super(xr4Var.a);
        this.a = xr4Var.a;
        this.b = xr4Var.b;
        this.c = xr4Var.c;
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
            xr4[] xr4VarArr = (xr4[]) spanned.getSpans(0, spanned.length(), xr4.class);
            int length = xr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                xr4 xr4Var = xr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = xr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (xr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(xr4Var);
                    int spanEnd = r4.getSpanEnd(xr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? kh6.A(xr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : xr4Var.a;
                        r4.removeSpan(xr4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new xr4(xr4Var, z), spanStart, A.length() + spanStart, 33);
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
        fvb fvbVar = this.c;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public xr4(String str, fvb fvbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = fvbVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
