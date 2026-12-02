// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
