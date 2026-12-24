// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yld extends c4 implements cp9 {
    public static final Parcelable.Creator<yld> CREATOR = new fkd((byte) 10);
    public final ArrayList a;
    public final String b;

    public yld(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // cp9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.n(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.s(parcel, r);
    }
}
