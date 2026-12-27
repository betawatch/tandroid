// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y8a extends c4 {
    public static final Parcelable.Creator<y8a> CREATOR = new wrg((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.k(parcel, 3, this.b, i);
        s4h.k(parcel, 4, this.c, i);
        long j = this.d;
        s4h.q(parcel, 5, 8);
        parcel.writeLong(j);
        s4h.c(parcel, 6, this.e);
        s4h.s(parcel, r);
        this.c = null;
    }
}
