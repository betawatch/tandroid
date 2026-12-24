// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y89 extends c4 {
    public static final Parcelable.Creator<y89> CREATOR;
    public final c99 a;
    public final ste b;
    public final ArrayList c;

    static {
        s1e.y(2, u0e.a, u0e.b);
        CREATOR = new ynd((byte) 27);
    }

    public y89(String str, byte[] bArr, ArrayList arrayList) {
        ste steVar = ste.c;
        ste o = ste.o(bArr.length, bArr);
        saf.h(str);
        try {
            this.a = c99.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (b99 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y89)) {
            return false;
        }
        y89 y89Var = (y89) obj;
        ArrayList arrayList = y89Var.c;
        if (!this.a.equals(y89Var.a) || !p9f.a(this.b, y89Var.b)) {
            return false;
        }
        ArrayList arrayList2 = this.c;
        return arrayList2 == null ? arrayList == null : arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = e7e.b(this.b.p());
        return o40.l(m0c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        this.a.getClass();
        vcf.l(parcel, 2, "public-key");
        vcf.c(parcel, 3, this.b.p());
        vcf.p(parcel, 4, this.c);
        vcf.s(parcel, r);
    }
}
