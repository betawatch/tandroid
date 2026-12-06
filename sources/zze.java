// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zze extends c4 {
    public static final Parcelable.Creator<zze> CREATOR = new tue((byte) 17);
    public Bundle a;
    public eb4[] b;
    public int c;
    public yu2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.b(parcel, 1, this.a);
        u6f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        u6f.k(parcel, 4, this.d, i);
        u6f.s(parcel, r);
    }
}
