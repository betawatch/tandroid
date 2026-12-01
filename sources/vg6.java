// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vg6 extends c4 implements dj9 {
    public static final Parcelable.Creator<vg6> CREATOR = new ffd((byte) 3);
    public final Status a;
    public final wg6 b;

    public vg6(Status status, wg6 wg6Var) {
        this.a = status;
        this.b = wg6Var;
    }

    @Override // dj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.k(parcel, 2, this.b, i);
        y3f.s(parcel, r);
    }
}
