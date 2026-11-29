// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wcd extends c4 {
    public static final Parcelable.Creator<wcd> CREATOR = new iod((byte) 4);
    public final PointF[] a;
    public final int b;

    public wcd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.o(parcel, 2, this.a, i);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
