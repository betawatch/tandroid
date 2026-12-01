// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ye0 extends c4 {
    public static final Parcelable.Creator<ye0> CREATOR = new rqd(20);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        x3f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        x3f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        x3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.l(parcel, 9, this.n);
        x3f.s(parcel, r);
    }
}
