// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w25 extends c4 {
    public static final Parcelable.Creator<w25> CREATOR = new jz6((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public w25(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.b(parcel, 3, this.c);
        m1f.s(parcel, r);
    }
}
