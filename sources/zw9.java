// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class zw9 extends c4 {
    public static final Parcelable.Creator<zw9> CREATOR = new ase((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.k(parcel, 4, this.c, i);
        long j = this.d;
        y3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        y3f.c(parcel, 6, this.e);
        y3f.s(parcel, r);
        this.c = null;
    }
}
