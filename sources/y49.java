// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y49 extends c4 {
    public static final Parcelable.Creator<y49> CREATOR;
    public final c59 a;
    public final sne b;
    public final ArrayList c;

    static {
        qvd.y(2, dxd.a, dxd.b);
        CREATOR = new yhd((byte) 27);
    }

    public y49(String str, byte[] bArr, ArrayList arrayList) {
        sne sneVar = sne.c;
        sne o = sne.o(bArr.length, bArr);
        r4f.h(str);
        try {
            this.a = c59.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (b59 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y49)) {
            return false;
        }
        y49 y49Var = (y49) obj;
        ArrayList arrayList = y49Var.c;
        if (!this.a.equals(y49Var.a) || !o3f.a(this.b, y49Var.b)) {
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
        String b = e1e.b(this.b.p());
        return f10.k(pvb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        this.a.getClass();
        u6f.l(parcel, 2, "public-key");
        u6f.c(parcel, 3, this.b.p());
        u6f.p(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
