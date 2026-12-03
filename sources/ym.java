// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ ym(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((am2) obj2);
                spanStart2 = spanned.getSpanStart((am2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((esb) obj2);
                spanStart2 = spanned.getSpanStart((esb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((qp9) obj2);
                spanStart2 = spanned.getSpanStart((qp9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
