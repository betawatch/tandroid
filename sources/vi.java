// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vi extends pu7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(Context context, atb atbVar, int[] iArr) {
        super(context, atbVar);
        this.z0 = iArr;
    }

    @Override // pu7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? ue6.M0(2131748050, null) : i2 < 60 ? ue6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? ue6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? ue6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ue6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ue6.G(i2 / 44640, "Months", new Object[0]) : ue6.G(i2 / 525600, "Years", new Object[0]);
    }
}
