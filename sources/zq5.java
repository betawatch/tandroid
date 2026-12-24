// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zq5 extends c4 {
    public static final Parcelable.Creator<zq5> CREATOR = new z8e(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public zq5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.c(parcel, 3, this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
