// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xpd extends c4 {
    public static final Parcelable.Creator<xpd> CREATOR = new fpd(6);
    public final ipd a;
    public final ipd b;

    public xpd(ipd ipdVar, ipd ipdVar2) {
        this.a = ipdVar;
        this.b = ipdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpd)) {
            return false;
        }
        xpd xpdVar = (xpd) obj;
        return ef1.d(this.a, xpdVar.a) && ef1.d(this.b, xpdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
