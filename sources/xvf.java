// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xvf extends c4 {
    public static final Parcelable.Creator<xvf> CREATOR = new rid((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public xvf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xvf)) {
            return false;
        }
        xvf xvfVar = (xvf) obj;
        return this.a == xvfVar.a && this.b == xvfVar.b && this.c == xvfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.s(parcel, r);
    }
}
