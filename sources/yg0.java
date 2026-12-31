// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yg0 extends kpa {
    public final /* synthetic */ byte R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yg0(Context context, byte b) {
        super(context);
        this.R0 = b;
    }

    @Override // kpa
    public final boolean k(CharSequence charSequence) {
        switch (this.R0) {
            case 0:
                return l(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 1:
            case 2:
            case 3:
            default:
                return super.k(charSequence);
            case 4:
                return l(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 6:
                return l(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
        }
    }

    @Override // kpa
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.R0) {
            case 1:
                return super.l(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            case 2:
                return super.l(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override // kpa, android.view.View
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
