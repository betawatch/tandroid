// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zwd extends c4 {
    public static final Parcelable.Creator<zwd> CREATOR = new evd((byte) 18);
    public final String a;

    public zwd(String str) {
        mif.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zwd) {
            return this.a.equals(((zwd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
