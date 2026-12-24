// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wvd extends c4 {
    public static final Parcelable.Creator<wvd> CREATOR = new vtd((byte) 12);
    public final int a;
    public final vx2 b;
    public final hwd c;

    public wvd(int i, vx2 vx2Var, hwd hwdVar) {
        this.a = i;
        this.b = vx2Var;
        this.c = hwdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 2, this.b, i);
        umf.k(parcel, 3, this.c, i);
        umf.s(parcel, r);
    }
}
