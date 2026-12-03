// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xxe extends c4 {
    public static final Parcelable.Creator<xxe> CREATOR = new yse((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public xxe(int i, int i2, float f, int i3) {
        if (i != 1) {
            pf6.i("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(1);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
