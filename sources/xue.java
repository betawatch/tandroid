// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xue extends c4 {
    public static final Parcelable.Creator<xue> CREATOR = new rpe((byte) 17);
    public Bundle a;
    public da4[] b;
    public int c;
    public eu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.b(parcel, 1, this.a);
        m1f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        m1f.k(parcel, 4, this.d, i);
        m1f.s(parcel, r);
    }
}
