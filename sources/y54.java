// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y54 extends InputFilter.LengthFilter {
    public final /* synthetic */ a64 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y54(a64 a64Var) {
        super(128);
        this.a = a64Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            ol.A3(this.a.a);
            vx0.E.a();
        }
        return filter;
    }
}
