// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class znf extends c4 implements cp9 {
    public static final Parcelable.Creator<znf> CREATOR = new fjf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // cp9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.p(parcel, 2, this.b);
        vcf.m(parcel, 3, this.c);
        vcf.s(parcel, r);
    }
}
