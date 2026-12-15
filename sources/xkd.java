// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xkd extends c4 {
    public static final Parcelable.Creator<xkd> CREATOR = new dkd((byte) 11);
    public final long a;

    public xkd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xkd) && this.a == ((xkd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9f.s(parcel, r);
    }
}
