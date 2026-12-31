// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vkg extends e4 {
    public static final Parcelable.Creator<vkg> CREATOR = new pig((byte) 19);
    public final znh a;
    public final znh b;
    public final znh c;
    public final int d;

    public vkg(znh znhVar, znh znhVar2, znh znhVar3, int i) {
        this.a = znhVar;
        this.b = znhVar2;
        this.c = znhVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vkg)) {
            return false;
        }
        vkg vkgVar = (vkg) obj;
        return t5i.a(this.a, vkgVar.a) && t5i.a(this.b, vkgVar.b) && t5i.a(this.c, vkgVar.c) && this.d == vkgVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        znh znhVar = this.a;
        String b = u2h.b(znhVar == null ? null : znhVar.p());
        znh znhVar2 = this.b;
        String b2 = u2h.b(znhVar2 == null ? null : znhVar2.p());
        znh znhVar3 = this.c;
        String b3 = u2h.b(znhVar3 != null ? znhVar3.p() : null);
        StringBuilder o = loa.o("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        o.append(b3);
        o.append(", getPinUvAuthProtocol=");
        return loa.l(o, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        znh znhVar = this.a;
        o8i.c(parcel, 1, znhVar == null ? null : znhVar.p());
        znh znhVar2 = this.b;
        o8i.c(parcel, 2, znhVar2 == null ? null : znhVar2.p());
        znh znhVar3 = this.c;
        o8i.c(parcel, 3, znhVar3 != null ? znhVar3.p() : null);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
