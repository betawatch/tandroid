// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yj0 extends c4 {
    public static final Parcelable.Creator<yj0> CREATOR = new mbf((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public yj0(boolean z, byte[] bArr, String str) {
        if (z) {
            t2h.h(bArr);
            t2h.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj0)) {
            return false;
        }
        yj0 yj0Var = (yj0) obj;
        return this.a == yj0Var.a && Arrays.equals(this.b, yj0Var.b) && Objects.equals(this.c, yj0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        s4h.c(parcel, 2, this.b);
        s4h.l(parcel, 3, this.c);
        s4h.s(parcel, r);
    }
}
