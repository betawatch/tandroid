// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wg9 extends c4 {
    public static final Parcelable.Creator<wg9> CREATOR = new a27((byte) 17);
    public final Bundle a;
    public ht b;

    public wg9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.b(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
