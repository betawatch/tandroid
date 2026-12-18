// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wze extends c4 {
    public static final Parcelable.Creator<wze> CREATOR = new roe((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public wze(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        hkf.s(parcel, r);
    }
}
