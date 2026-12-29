// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vni extends c4 {
    public static final Parcelable.Creator<vni> CREATOR = new zag((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public vni(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vni)) {
            return false;
        }
        vni vniVar = (vni) obj;
        return this.a == vniVar.a && this.b == vniVar.b && this.c == vniVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.s(parcel, r);
    }
}
