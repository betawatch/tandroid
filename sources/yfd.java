// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yfd extends c4 {
    public static final Parcelable.Creator<yfd> CREATOR = new efd((byte) 11);
    public final long a;

    public yfd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yfd) && this.a == ((yfd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        x3f.s(parcel, r);
    }
}
