// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new tue((byte) 9);
    public double a;
    public double b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        double d = this.a;
        u6f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        u6f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        u6f.s(parcel, r);
    }
}
