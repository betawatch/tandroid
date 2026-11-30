// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ye0 extends c4 {
    public static final Parcelable.Creator<ye0> CREATOR = new fpe((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        int i2 = this.c;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.s(parcel, r);
    }
}
