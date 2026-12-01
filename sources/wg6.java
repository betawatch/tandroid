// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wg6 extends c4 implements dj9 {
    public static final Parcelable.Creator<wg6> CREATOR = new efd((byte) 3);
    public final Status a;
    public final xg6 b;

    public wg6(Status status, xg6 xg6Var) {
        this.a = status;
        this.b = xg6Var;
    }

    @Override // dj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.k(parcel, 2, this.b, i);
        x3f.s(parcel, r);
    }
}
