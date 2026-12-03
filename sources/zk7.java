// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zk7 extends c4 {
    public static final Parcelable.Creator<zk7> CREATOR = new i17((byte) 29);
    public final boolean a;
    public final int b;

    public zk7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.s(parcel, r);
    }
}
