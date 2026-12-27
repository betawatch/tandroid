// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xh0 extends i5b {
    public final /* synthetic */ byte R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh0(Context context, byte b) {
        super(context);
        this.R0 = b;
    }

    @Override // i5b
    public final boolean k(CharSequence charSequence) {
        switch (this.R0) {
            case 0:
                return l(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 4:
                return l(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // i5b
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.R0) {
            case 1:
                return super.l(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            case 2:
                return super.l(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override // i5b, android.view.View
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
