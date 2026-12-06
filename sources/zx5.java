// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zx5 extends c4 {
    public static final Parcelable.Creator<zx5> CREATOR = new fdf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.h(parcel, 2, this.a);
        u6f.l(parcel, 4, this.b);
        u6f.l(parcel, 5, this.c);
        u6f.h(parcel, 6, this.d);
        boolean z = this.e;
        u6f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.l(parcel, 8, this.f);
        u6f.s(parcel, r);
    }
}
