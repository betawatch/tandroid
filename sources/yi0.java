// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yi0 extends e4 {
    public static final Parcelable.Creator<yi0> CREATOR = new reg((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public yi0(boolean z, byte[] bArr, String str) {
        if (z) {
            c7i.h(bArr);
            c7i.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi0)) {
            return false;
        }
        yi0 yi0Var = (yi0) obj;
        return this.a == yi0Var.a && Arrays.equals(this.b, yi0Var.b) && Objects.equals(this.c, yi0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.c(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        c9i.s(parcel, r);
    }
}
