// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zi7 extends c4 {
    public static final Parcelable.Creator<zi7> CREATOR = new jz6((byte) 29);
    public final boolean a;
    public final int b;

    public zi7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
