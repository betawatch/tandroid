// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
