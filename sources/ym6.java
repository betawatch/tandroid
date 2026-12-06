// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ym6 extends c4 {
    public static final Parcelable.Creator<ym6> CREATOR = new tue((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 3, this.b);
        double d = this.c;
        u6f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        u6f.l(parcel, 5, this.d);
        long j = this.e;
        u6f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        u6f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        u6f.s(parcel, r);
    }
}
