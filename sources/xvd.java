// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xvd extends c4 {
    public static final Parcelable.Creator<xvd> CREATOR = new evd((byte) 11);
    public final long a;

    public xvd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xvd) && this.a == ((xvd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        hkf.s(parcel, r);
    }
}
