// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xei extends c4 {
    public static final Parcelable.Creator<xei> CREATOR = new d2i((byte) 24);
    public final boolean a;
    public final ArrayList b;

    public xei(ArrayList arrayList, boolean z) {
        this.a = z;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xei.class != obj.getClass()) {
            return false;
        }
        xei xeiVar = (xei) obj;
        if (this.a != xeiVar.a) {
            return false;
        }
        Object obj2 = xeiVar.b;
        ArrayList arrayList = this.b;
        if (arrayList != obj2) {
            return arrayList != null && arrayList.equals(obj2);
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    public final String toString() {
        return "AppWearDetailsParcelable{isWatchface=" + this.a + ", watchfaceCategories=" + String.valueOf(this.b) + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.n(parcel, 2, this.b);
        wwh.s(parcel, r);
    }
}
