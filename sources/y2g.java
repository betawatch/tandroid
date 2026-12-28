// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y2g extends c4 {
    public static final Parcelable.Creator<y2g> CREATOR = new r37((byte) 26);
    public final List a;

    public y2g(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.h(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
