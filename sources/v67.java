// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v67 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final sr6 e = new sr6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<v67> CREATOR = new z8e((byte) 1);

    public v67(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v67)) {
            return false;
        }
        v67 v67Var = (v67) obj;
        return this.a == v67Var.a && this.b == v67Var.b && this.c == v67Var.c && this.d == v67Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        umf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.s(parcel, r);
    }
}
