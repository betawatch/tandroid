// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y2a extends c4 {
    public static final Parcelable.Creator<y2a> CREATOR = new t0f((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.k(parcel, 3, this.b, i);
        vcf.k(parcel, 4, this.c, i);
        long j = this.d;
        vcf.q(parcel, 5, 8);
        parcel.writeLong(j);
        vcf.c(parcel, 6, this.e);
        vcf.s(parcel, r);
        this.c = null;
    }
}
