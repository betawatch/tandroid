// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yzd extends c4 {
    public static final Parcelable.Creator<yzd> CREATOR = new sxd((byte) 19);
    public final e3f a;
    public final e3f b;
    public final e3f c;
    public final int d;

    public yzd(e3f e3fVar, e3f e3fVar2, e3f e3fVar3, int i) {
        this.a = e3fVar;
        this.b = e3fVar2;
        this.c = e3fVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yzd)) {
            return false;
        }
        yzd yzdVar = (yzd) obj;
        return tjf.a(this.a, yzdVar.a) && tjf.a(this.b, yzdVar.b) && tjf.a(this.c, yzdVar.c) && this.d == yzdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        e3f e3fVar = this.a;
        String b = ehe.b(e3fVar == null ? null : e3fVar.p());
        e3f e3fVar2 = this.b;
        String b2 = ehe.b(e3fVar2 == null ? null : e3fVar2.p());
        e3f e3fVar3 = this.c;
        String b3 = ehe.b(e3fVar3 != null ? e3fVar3.p() : null);
        StringBuilder l = xyb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return xyb.i(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        e3f e3fVar = this.a;
        umf.c(parcel, 1, e3fVar == null ? null : e3fVar.p());
        e3f e3fVar2 = this.b;
        umf.c(parcel, 2, e3fVar2 == null ? null : e3fVar2.p());
        e3f e3fVar3 = this.c;
        umf.c(parcel, 3, e3fVar3 != null ? e3fVar3.p() : null);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
