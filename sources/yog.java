// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yog extends c4 {
    public static final Parcelable.Creator<yog> CREATOR = new mag((byte) 27);
    public final int a;
    public final int b;

    public yog(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.s(parcel, r);
    }
}
