// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zq7 extends c4 {
    public static final Parcelable.Creator<zq7> CREATOR = new eqf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public zq7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.l(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
