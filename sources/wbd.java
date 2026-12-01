// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wbd extends c4 {
    public static final Parcelable.Creator<wbd> CREATOR = new kbd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public wbd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        x3f.s(parcel, r);
    }
}
