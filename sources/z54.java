// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z54 extends InputFilter.LengthFilter {
    public final /* synthetic */ b64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z54(b64 b64Var) {
        super(128);
        this.a = b64Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            pl.B3(this.a.a);
            wx0.E.a();
        }
        return filter;
    }
}
