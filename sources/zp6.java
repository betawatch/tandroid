// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zp6 extends c4 {
    public static final Parcelable.Creator<zp6> CREATOR = new mnh((byte) 10);
    public String a;
    public aq6 b;
    public rpe c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.k(parcel, 5, this.c, i);
        n0i.s(parcel, r);
    }
}
