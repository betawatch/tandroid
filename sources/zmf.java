// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zmf extends c4 {
    public static final Parcelable.Creator<zmf> CREATOR = new qdf((byte) 19);
    public final long a;
    public final doe b;
    public final doe c;
    public final doe d;

    public zmf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        f5f.h(bArr);
        doe o = doe.o(bArr.length, bArr);
        f5f.h(bArr2);
        doe o2 = doe.o(bArr2.length, bArr2);
        f5f.h(bArr3);
        doe o3 = doe.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zmf)) {
            return false;
        }
        zmf zmfVar = (zmf) obj;
        return this.a == zmfVar.a && d4f.a(this.b, zmfVar.b) && d4f.a(this.c, zmfVar.c) && d4f.a(this.d, zmfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        i7f.c(parcel, 2, this.b.p());
        i7f.c(parcel, 3, this.c.p());
        i7f.c(parcel, 4, this.d.p());
        i7f.s(parcel, r);
    }
}
