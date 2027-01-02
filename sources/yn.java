// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                spanStart = spanned.getSpanStart((uj2) obj2);
                spanStart2 = spanned.getSpanStart((uj2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((jte) obj2);
                spanStart2 = spanned.getSpanStart((jte) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((zj9) obj2);
                spanStart2 = spanned.getSpanStart((zj9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
