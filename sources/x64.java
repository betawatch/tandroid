// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x64 extends InputFilter.LengthFilter {
    public final /* synthetic */ z64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x64(z64 z64Var) {
        super(128);
        this.a = z64Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            bm.C3(this.a.a);
            gy0.E.a();
        }
        return filter;
    }
}
