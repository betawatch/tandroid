// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w1f extends c4 {
    public static final Parcelable.Creator<w1f> CREATOR = new xwe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public w1f(int i, int i2, float f, int i3) {
        if (i != 1) {
            ei6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
