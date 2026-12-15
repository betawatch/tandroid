// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yb4 extends c4 {
    public static final Parcelable.Creator<yb4> CREATOR = new fpd(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public yb4(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yb4) {
            yb4 yb4Var = (yb4) obj;
            if (j6f.a(this.a, yb4Var.a) && b() == yb4Var.b() && this.d == yb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        yt4 yt4Var = new yt4(this);
        yt4Var.e(this.a, "name");
        yt4Var.e(Long.valueOf(b()), "version");
        yt4Var.e(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return yt4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        o9f.q(parcel, 3, 8);
        parcel.writeLong(b);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o9f.s(parcel, r);
    }

    public yb4(String str, long j) {
        this(str, -1, j, false);
    }
}
