// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class znd extends c4 {
    public static final Parcelable.Creator<znd> CREATOR = new dkd((byte) 26);
    public final String a;
    public final ArrayList b;

    public znd(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        z6f.h(str);
        z6f.h(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || znd.class != obj.getClass()) {
            return false;
        }
        znd zndVar = (znd) obj;
        String str = zndVar.a;
        String str2 = this.a;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        ArrayList arrayList = zndVar.b;
        ArrayList arrayList2 = this.b;
        return arrayList2 != null ? arrayList2.equals(arrayList) : arrayList == null;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = ((str != null ? str.hashCode() : 0) + 31) * 31;
        ArrayList arrayList = this.b;
        return hashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return o40.k("CapabilityInfo{", this.a, ", ", String.valueOf(this.b), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.p(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
