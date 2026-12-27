// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ybf extends c4 {
    public static final Parcelable.Creator<ybf> CREATOR = new mbf((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public ybf(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.l(parcel, 2, this.b);
        s4h.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        s4h.s(parcel, r);
    }
}
