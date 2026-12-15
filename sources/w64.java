// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w64 extends InputFilter.LengthFilter {
    public final /* synthetic */ y64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w64(y64 y64Var) {
        super(128);
        this.a = y64Var;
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
