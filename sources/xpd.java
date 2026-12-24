// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xpd extends c4 {
    public static final Parcelable.Creator<xpd> CREATOR = new ynd((byte) 18);
    public final String a;

    public xpd(String str) {
        saf.h(str);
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
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
