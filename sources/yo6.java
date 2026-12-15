// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yo6 extends c4 {
    public static final Parcelable.Creator<yo6> CREATOR = new xwe((byte) 10);
    public String a;
    public zo6 b;
    public p1c c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.k(parcel, 5, this.c, i);
        c9f.s(parcel, r);
    }
}
