// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xng extends c4 {
    public static final Parcelable.Creator<xng> CREATOR = new mag((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public xng(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        g6h.l(parcel, 4, this.a);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
