// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ymd extends c4 {
    public static final Parcelable.Creator<ymd> CREATOR = new okd((byte) 19);
    public final iqe a;
    public final iqe b;
    public final iqe c;
    public final int d;

    public ymd(iqe iqeVar, iqe iqeVar2, iqe iqeVar3, int i) {
        this.a = iqeVar;
        this.b = iqeVar2;
        this.c = iqeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ymd)) {
            return false;
        }
        ymd ymdVar = (ymd) obj;
        return j6f.a(this.a, ymdVar.a) && j6f.a(this.b, ymdVar.b) && j6f.a(this.c, ymdVar.c) && this.d == ymdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        iqe iqeVar = this.a;
        String b = u3e.b(iqeVar == null ? null : iqeVar.p());
        iqe iqeVar2 = this.b;
        String b2 = u3e.b(iqeVar2 == null ? null : iqeVar2.p());
        iqe iqeVar3 = this.c;
        String b3 = u3e.b(iqeVar3 != null ? iqeVar3.p() : null);
        StringBuilder l = l4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return qs9.k(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        iqe iqeVar = this.a;
        o9f.c(parcel, 1, iqeVar == null ? null : iqeVar.p());
        iqe iqeVar2 = this.b;
        o9f.c(parcel, 2, iqeVar2 == null ? null : iqeVar2.p());
        iqe iqeVar3 = this.c;
        o9f.c(parcel, 3, iqeVar3 != null ? iqeVar3.p() : null);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.s(parcel, r);
    }
}
