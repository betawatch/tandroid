// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vyf extends c4 {
    public static final Parcelable.Creator<vyf> CREATOR = new psf(11);
    public final float a;
    public final int b;

    public vyf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.s(parcel, r);
    }
}
