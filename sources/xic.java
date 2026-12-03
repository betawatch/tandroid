// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xic extends c4 {
    public static final Parcelable.Creator<xic> CREATOR = new ukd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public xic(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xic)) {
            return false;
        }
        xic xicVar = (xic) obj;
        return this.a == xicVar.a && this.b == xicVar.b && this.c == xicVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
