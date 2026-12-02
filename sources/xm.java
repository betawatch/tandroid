// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
