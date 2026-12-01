// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vi extends ou7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(Context context, ysb ysbVar, int[] iArr) {
        super(context, ysbVar);
        this.z0 = iArr;
    }

    @Override // ou7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? ve6.M0(2131748053, null) : i2 < 60 ? ve6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? ve6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? ve6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ve6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ve6.G(i2 / 44640, "Months", new Object[0]) : ve6.G(i2 / 525600, "Years", new Object[0]);
    }
}
