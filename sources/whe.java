// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class whe extends c4 {
    public static final Parcelable.Creator<whe> CREATOR = new q6e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public whe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        m1f.s(parcel, r);
    }
}
