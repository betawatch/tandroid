// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xi0 extends e4 {
    public static final Parcelable.Creator<xi0> CREATOR = new reg((byte) 20);
    public final boolean a;
    public final String b;

    public xi0(String str, boolean z) {
        if (z) {
            c7i.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi0)) {
            return false;
        }
        xi0 xi0Var = (xi0) obj;
        return this.a == xi0Var.a && y5i.a(this.b, xi0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.l(parcel, 2, this.b);
        c9i.s(parcel, r);
    }
}
