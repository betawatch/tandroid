// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ xm(Spanned spanned, byte b) {
        this.a = b;
        this.b = spanned;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int spanStart;
        int spanStart2;
        byte b = this.a;
        Spanned spanned = this.b;
        switch (b) {
            case 0:
                return Integer.compare(spanned.getSpanStart((ReplacementSpan) obj), spanned.getSpanStart((ReplacementSpan) obj2));
            case 1:
                spanStart = spanned.getSpanStart((zl2) obj2);
                spanStart2 = spanned.getSpanStart((zl2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((dsb) obj2);
                spanStart2 = spanned.getSpanStart((dsb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((pp9) obj2);
                spanStart2 = spanned.getSpanStart((pp9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
