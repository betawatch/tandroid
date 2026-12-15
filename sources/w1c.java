// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class w1c extends c4 {
    public static final Parcelable.Creator<w1c> CREATOR = new hxe(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        long j = this.a;
        m9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        m9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        m9f.s(parcel, r);
    }
}
