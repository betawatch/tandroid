// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xbd extends c4 {
    public static final Parcelable.Creator<xbd> CREATOR = new lbd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public xbd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.l(parcel, 2, this.b);
        y3f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        y3f.s(parcel, r);
    }
}
