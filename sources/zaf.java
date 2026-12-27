// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zaf extends c4 {
    public static final Parcelable.Creator<zaf> CREATOR = new aa7((byte) 26);
    public final List a;

    public zaf(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = s4h.r(parcel, 20293);
        s4h.h(parcel, 1, this.a);
        s4h.s(parcel, r);
    }
}
