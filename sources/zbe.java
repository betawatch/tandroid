// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zbe extends c4 {
    public static final Parcelable.Creator<zbe> CREATOR = new tbe((byte) 12);
    public final sne a;
    public final sne b;

    public zbe(sne sneVar, sne sneVar2) {
        this.a = sneVar;
        this.b = sneVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zbe)) {
            return false;
        }
        zbe zbeVar = (zbe) obj;
        return o3f.a(this.a, zbeVar.a) && o3f.a(this.b, zbeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        sne sneVar = this.a;
        u6f.c(parcel, 1, sneVar == null ? null : sneVar.p());
        sne sneVar2 = this.b;
        u6f.c(parcel, 2, sneVar2 != null ? sneVar2.p() : null);
        u6f.s(parcel, r);
    }
}
