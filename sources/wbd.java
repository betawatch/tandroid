// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wbd extends c4 {
    public static final Parcelable.Creator<wbd> CREATOR = new k17((byte) 26);
    public final List a;

    public wbd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.h(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
