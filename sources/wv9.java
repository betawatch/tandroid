// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wv9 extends c4 {
    public static final Parcelable.Creator<wv9> CREATOR = new xqe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.k(parcel, 4, this.c, i);
        long j = this.d;
        u2f.q(parcel, 5, 8);
        parcel.writeLong(j);
        u2f.c(parcel, 6, this.e);
        u2f.s(parcel, r);
        this.c = null;
    }
}
