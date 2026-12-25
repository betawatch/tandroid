// default package

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wa4 extends InputFilter.LengthFilter {
    public final /* synthetic */ ya4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa4(ya4 ya4Var) {
        super(128);
        this.a = ya4Var;
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            cn.D3(this.a.a);
            sz0.H.a();
        }
        return filter;
    }
}
