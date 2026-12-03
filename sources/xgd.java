// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xgd extends c4 {
    public static final Parcelable.Creator<xgd> CREATOR = new dgd((byte) 11);
    public final long a;

    public xgd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xgd) && this.a == ((xgd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        v4f.s(parcel, r);
    }
}
