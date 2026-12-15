// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vxf extends c4 {
    public static final Parcelable.Creator<vxf> CREATOR = new qkd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public vxf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vxf)) {
            return false;
        }
        vxf vxfVar = (vxf) obj;
        return this.a == vxfVar.a && this.b == vxfVar.b && this.c == vxfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.s(parcel, r);
    }
}
