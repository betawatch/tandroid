// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xh0 extends j4b {
    public final /* synthetic */ byte R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh0(Context context, byte b) {
        super(context);
        this.R0 = b;
    }

    @Override // j4b
    public final boolean k(CharSequence charSequence) {
        switch (this.R0) {
            case 0:
                return l(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 4:
                return l(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // j4b
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.R0) {
            case 1:
                return super.l(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            case 2:
                return super.l(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override // j4b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.R0) {
            case 3:
                super.onMeasure(i, i2);
                setPivotY(getMeasuredHeight() / 2.0f);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }
}
