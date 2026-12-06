// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wx6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final zi6 e = new zi6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<wx6> CREATOR = new mtd((byte) 1);

    public wx6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx6)) {
            return false;
        }
        wx6 wx6Var = (wx6) obj;
        return this.a == wx6Var.a && this.b == wx6Var.b && this.c == wx6Var.c && this.d == wx6Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        u6f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.s(parcel, r);
    }
}
