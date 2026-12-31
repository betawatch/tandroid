// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yn implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ yn(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((qk2) obj2);
                spanStart2 = spanned.getSpanStart((qk2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((fte) obj2);
                spanStart2 = spanned.getSpanStart((fte) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((eo9) obj2);
                spanStart2 = spanned.getSpanStart((eo9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
