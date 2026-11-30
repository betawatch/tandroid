// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yf6 extends c4 implements zh9 {
    public static final Parcelable.Creator<yf6> CREATOR = new bed((byte) 3);
    public final Status a;
    public final zf6 b;

    public yf6(Status status, zf6 zf6Var) {
        this.a = status;
        this.b = zf6Var;
    }

    @Override // zh9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.k(parcel, 2, this.b, i);
        u2f.s(parcel, r);
    }
}
