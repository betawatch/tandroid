// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zfd extends c4 {
    public static final Parcelable.Creator<zfd> CREATOR = new ffd((byte) 11);
    public final long a;

    public zfd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zfd) && this.a == ((zfd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        y3f.s(parcel, r);
    }
}
