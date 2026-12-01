// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yfd extends c4 {
    public static final Parcelable.Creator<yfd> CREATOR = new ffd(10);
    public double a;
    public boolean b;
    public int c;
    public vr d;
    public int e;
    public nkd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yfd)) {
            return false;
        }
        yfd yfdVar = (yfd) obj;
        if (this.a == yfdVar.a && this.b == yfdVar.b && this.c == yfdVar.c && ee1.d(this.d, yfdVar.d) && this.e == yfdVar.e) {
            nkd nkdVar = this.f;
            if (ee1.d(nkdVar, nkdVar) && this.h == yfdVar.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, Double.valueOf(this.h)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        double d = this.a;
        y3f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        y3f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        y3f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        y3f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        y3f.s(parcel, r);
    }
}
