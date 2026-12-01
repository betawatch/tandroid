// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ye0 extends c4 {
    public static final Parcelable.Creator<ye0> CREATOR = new sqd(20);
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
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        y3f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        y3f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        y3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.l(parcel, 9, this.n);
        y3f.s(parcel, r);
    }
}
