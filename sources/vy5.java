// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vy5 extends c4 {
    public static final Parcelable.Creator<vy5> CREATOR = new gre((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public vy5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
