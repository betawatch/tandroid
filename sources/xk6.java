// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xk6 extends c4 implements cp9 {
    public static final Parcelable.Creator<xk6> CREATOR = new ynd((byte) 3);
    public final Status a;
    public final yk6 b;

    public xk6(Status status, yk6 yk6Var) {
        this.a = status;
        this.b = yk6Var;
    }

    @Override // cp9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.k(parcel, 2, this.b, i);
        vcf.s(parcel, r);
    }
}
