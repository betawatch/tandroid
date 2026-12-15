// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wmd extends c4 {
    public static final Parcelable.Creator<wmd> CREATOR = new mkd((byte) 19);
    public final gqe a;
    public final gqe b;
    public final gqe c;
    public final int d;

    public wmd(gqe gqeVar, gqe gqeVar2, gqe gqeVar3, int i) {
        this.a = gqeVar;
        this.b = gqeVar2;
        this.c = gqeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wmd)) {
            return false;
        }
        wmd wmdVar = (wmd) obj;
        return h6f.a(this.a, wmdVar.a) && h6f.a(this.b, wmdVar.b) && h6f.a(this.c, wmdVar.c) && this.d == wmdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        gqe gqeVar = this.a;
        String b = s3e.b(gqeVar == null ? null : gqeVar.p());
        gqe gqeVar2 = this.b;
        String b2 = s3e.b(gqeVar2 == null ? null : gqeVar2.p());
        gqe gqeVar3 = this.c;
        String b3 = s3e.b(gqeVar3 != null ? gqeVar3.p() : null);
        StringBuilder l = j4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ps9.k(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        gqe gqeVar = this.a;
        m9f.c(parcel, 1, gqeVar == null ? null : gqeVar.p());
        gqe gqeVar2 = this.b;
        m9f.c(parcel, 2, gqeVar2 == null ? null : gqeVar2.p());
        gqe gqeVar3 = this.c;
        m9f.c(parcel, 3, gqeVar3 != null ? gqeVar3.p() : null);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m9f.s(parcel, r);
    }
}
