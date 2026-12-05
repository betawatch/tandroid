// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                spanStart = spanned.getSpanStart((zl2) obj2);
                spanStart2 = spanned.getSpanStart((zl2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((rtb) obj2);
                spanStart2 = spanned.getSpanStart((rtb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((uq9) obj2);
                spanStart2 = spanned.getSpanStart((uq9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
