// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ya4 extends InputFilter.LengthFilter {
    public final /* synthetic */ ab4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya4(ab4 ab4Var) {
        super(128);
        this.a = ab4Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            cn.D3(this.a.a);
            tz0.H.a();
        }
        return filter;
    }
}
