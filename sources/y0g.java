// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y0g extends c4 {
    public static final Parcelable.Creator<y0g> CREATOR = new ynd((byte) 7);
    public final boolean a;

    public y0g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y0g) && this.a == ((y0g) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        vcf.s(parcel, r);
    }
}
