// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ved extends c4 {
    public static final Parcelable.Creator<ved> CREATOR = new bed((byte) 11);
    public final long a;

    public ved(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ved) && this.a == ((ved) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u2f.s(parcel, r);
    }
}
