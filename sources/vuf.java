// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vuf extends c4 {
    public static final Parcelable.Creator<vuf> CREATOR = new sff(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public vuf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m9f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        m9f.s(parcel, r);
    }
}
