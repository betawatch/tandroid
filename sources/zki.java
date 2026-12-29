// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zki extends c4 {
    public static final Parcelable.Creator<zki> CREATOR = new w5i(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public zki(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        n0i.s(parcel, r);
    }
}
