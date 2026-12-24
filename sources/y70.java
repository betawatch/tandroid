// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y70 extends c4 {
    public static final Parcelable.Creator<y70> CREATOR = new psf(2);
    public final s00 a;
    public final Boolean b;
    public final dxc c;
    public final bv9 d;

    public y70(String str, Boolean bool, String str2, String str3) {
        s00 a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = s00.a(str);
            } catch (av9 | r00 | x4e e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : dxc.a(str2);
        this.d = str3 != null ? bv9.a(str3) : null;
    }

    public final bv9 b() {
        bv9 bv9Var = this.d;
        if (bv9Var == null) {
            bv9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return bv9.b;
                }
                return null;
            }
        }
        return bv9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y70)) {
            return false;
        }
        y70 y70Var = (y70) obj;
        return tjf.a(this.a, y70Var.a) && tjf.a(this.b, y70Var.b) && tjf.a(this.c, y70Var.c) && tjf.a(b(), y70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = j19.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return y50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        s00 s00Var = this.a;
        umf.l(parcel, 2, s00Var == null ? null : s00Var.a);
        umf.a(parcel, 3, this.b);
        dxc dxcVar = this.c;
        umf.l(parcel, 4, dxcVar == null ? null : dxcVar.a);
        bv9 b = b();
        umf.l(parcel, 5, b != null ? b.a : null);
        umf.s(parcel, r);
    }
}
