// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xg0 extends nka {
    public final /* synthetic */ byte R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xg0(Context context, byte b) {
        super(context);
        this.R0 = b;
    }

    @Override // nka
    public final boolean k(CharSequence charSequence) {
        switch (this.R0) {
            case 0:
                return l(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 1:
            case 2:
            case 3:
            default:
                return super.k(charSequence);
            case 4:
                return l(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 5:
                return l(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
            case 6:
                return l(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), false);
        }
    }

    @Override // nka
    public final boolean l(CharSequence charSequence, boolean z) {
        switch (this.R0) {
            case 1:
                return super.l(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            case 2:
                return super.l(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), z);
            default:
                return super.l(charSequence, z);
        }
    }

    @Override // nka, android.view.View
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
