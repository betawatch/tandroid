// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xpd extends c4 {
    public static final Parcelable.Creator<xpd> CREATOR = new ynd((byte) 18);
    public final String a;

    public xpd(String str) {
        raf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xpd) {
            return this.a.equals(((xpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
