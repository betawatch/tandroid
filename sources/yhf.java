// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yhf extends c4 {
    public static final Parcelable.Creator<yhf> CREATOR = new kff(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public yhf(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        s4h.s(parcel, r);
    }
}
