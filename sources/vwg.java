// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vwg extends c4 {
    public static final Parcelable.Creator<vwg> CREATOR = new wrg((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public vwg(int i, int i2, float f, int i3) {
        if (i != 1) {
            no6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(1);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        s4h.s(parcel, r);
    }
}
