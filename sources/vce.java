// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vce extends c4 {
    public static final Parcelable.Creator<vce> CREATOR = new u8e((byte) 12);
    public final int a;
    public final boolean b;

    public vce(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        vcf.s(parcel, r);
    }
}
