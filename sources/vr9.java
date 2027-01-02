// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vr9 extends e4 {
    public static final Parcelable.Creator<vr9> CREATOR = new tuh((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.k(parcel, 3, this.b, i);
        c9i.k(parcel, 4, this.c, i);
        long j = this.d;
        c9i.q(parcel, 5, 8);
        parcel.writeLong(j);
        c9i.c(parcel, 6, this.e);
        c9i.s(parcel, r);
        this.c = null;
    }
}
