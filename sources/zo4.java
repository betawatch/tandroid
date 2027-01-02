// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zo4 extends URLSpan {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final kdc b;
    public final ute c;
    public final boolean d;

    public zo4(zo4 zo4Var, boolean z) {
        super(zo4Var.a);
        this.a = zo4Var.a;
        this.b = zo4Var.b;
        this.c = zo4Var.c;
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
            zo4[] zo4VarArr = (zo4[]) spanned.getSpans(0, spanned.length(), zo4.class);
            int length = zo4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                zo4 zo4Var = zo4VarArr[i];
                kdc kdcVar = zo4Var.b;
                if (kdcVar.flags != 0 && (zo4Var.d != z || (z && kdcVar.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(zo4Var);
                    int spanEnd = r4.getSpanEnd(zo4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        String A = z ? md6.A(zo4Var.b, System.currentTimeMillis(), Locale.getDefault(), false) : zo4Var.a;
                        r4.removeSpan(zo4Var);
                        r4.replace(spanStart, spanEnd, A);
                        r4.setSpan(new zo4(zo4Var, z), spanStart, A.length() + spanStart, 33);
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
        ute uteVar = this.c;
        if (uteVar != null) {
            uteVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color);
    }

    public zo4(String str, ute uteVar, kdc kdcVar) {
        super(str);
        this.a = str;
        this.b = kdcVar;
        this.c = uteVar;
        this.d = false;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
