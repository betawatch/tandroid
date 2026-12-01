// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zwe extends c4 {
    public static final Parcelable.Creator<zwe> CREATOR = new zre((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public zwe(int i, int i2, float f, int i3) {
        if (i != 1) {
            ue6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(1);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
