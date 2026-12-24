// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vb4 extends c4 {
    public static final Parcelable.Creator<vb4> CREATOR = new psd(18);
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
            if (o9f.a(this.a, vb4Var.a) && b() == vb4Var.b() && this.d == vb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        xq4 xq4Var = new xq4(this);
        xq4Var.l(this.a, "name");
        xq4Var.l(Long.valueOf(b()), "version");
        xq4Var.l(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return xq4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        ucf.q(parcel, 3, 8);
        parcel.writeLong(b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        ucf.s(parcel, r);
    }

    public vb4(String str, long j) {
        this(str, -1, j, false);
    }
}
