// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xhd extends c4 {
    public static final Parcelable.Creator<xhd> CREATOR = new zgd((byte) 7);
    public final String a;

    public xhd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xhd) {
            return txe.a(this.a, ((xhd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
