// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z56 extends c4 {
    public static final Parcelable.Creator<z56> CREATOR = new dvf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final j2e e;

    public z56(long j, int i, boolean z, String str, j2e j2eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = j2eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z56)) {
            return false;
        }
        z56 z56Var = (z56) obj;
        return this.a == z56Var.a && this.b == z56Var.b && this.c == z56Var.c && x5f.a(this.d, z56Var.d) && x5f.a(this.e, z56Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = go4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            z4e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    fd8.h();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            r.append(str);
        }
        if (this.c) {
            r.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            r.append(", moduleId=");
            r.append(str2);
        }
        j2e j2eVar = this.e;
        if (j2eVar != null) {
            r.append(", impersonation=");
            r.append(j2eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.l(parcel, 4, this.d);
        c9f.k(parcel, 5, this.e, i);
        c9f.s(parcel, r);
    }
}
