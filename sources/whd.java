// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class whd extends c4 {
    public static final Parcelable.Creator<whd> CREATOR = new efd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public whd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        x3f.s(parcel, r);
    }
}
