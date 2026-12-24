// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class znd extends c4 {
    public static final Parcelable.Creator<znd> CREATOR = new nzd((byte) 4);
    public final PointF[] a;
    public final int b;

    public znd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.o(parcel, 2, this.a, i);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        vcf.s(parcel, r);
    }
}
