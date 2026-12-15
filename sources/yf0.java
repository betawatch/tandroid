// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yf0 extends c4 {
    public static final Parcelable.Creator<yf0> CREATOR = new hee((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public xf0 f;
    public xf0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.k(parcel, 7, this.f, i);
        m9f.k(parcel, 8, this.h, i);
        m9f.s(parcel, r);
    }
}
