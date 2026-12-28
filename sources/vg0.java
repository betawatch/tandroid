// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vg0 extends c4 {
    public static final Parcelable.Creator<vg0> CREATOR = new sjh((byte) 15);
    public String a;
    public String b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
