// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wn implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ wn(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((cm2) obj2);
                spanStart2 = spanned.getSpanStart((cm2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((hhe) obj2);
                spanStart2 = spanned.getSpanStart((hhe) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((es9) obj2);
                spanStart2 = spanned.getSpanStart((es9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
