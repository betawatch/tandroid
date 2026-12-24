// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zq6 extends c4 implements vv9 {
    public static final Parcelable.Creator<zq6> CREATOR = new sxd((byte) 3);
    public final Status a;
    public final ar6 b;

    public zq6(Status status, ar6 ar6Var) {
        this.a = status;
        this.b = ar6Var;
    }

    @Override // vv9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.k(parcel, 2, this.b, i);
        umf.s(parcel, r);
    }
}
