// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vb4 extends c4 {
    public static final Parcelable.Creator<vb4> CREATOR = new tod(18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public vb4(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vb4) {
            vb4 vb4Var = (vb4) obj;
            if (x5f.a(this.a, vb4Var.a) && b() == vb4Var.b() && this.d == vb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        vt4 vt4Var = new vt4(this);
        vt4Var.e(this.a, "name");
        vt4Var.e(Long.valueOf(b()), "version");
        vt4Var.e(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return vt4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        c9f.q(parcel, 3, 8);
        parcel.writeLong(b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.s(parcel, r);
    }

    public vb4(String str, long j) {
        this(str, -1, j, false);
    }
}
