// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y60 extends c4 {
    public static final Parcelable.Creator<y60> CREATOR = new cqf(2);
    public final qz a;
    public final Boolean b;
    public final vuc c;
    public final kt9 d;

    public y60(String str, Boolean bool, String str2, String str3) {
        qz a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = qz.a(str);
            } catch (j2e | jt9 | pz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : vuc.a(str2);
        this.d = str3 != null ? kt9.a(str3) : null;
    }

    public final kt9 b() {
        kt9 kt9Var = this.d;
        if (kt9Var == null) {
            kt9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return kt9.b;
                }
                return null;
            }
        }
        return kt9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        return ghf.a(this.a, y60Var.a) && ghf.a(this.b, y60Var.b) && ghf.a(this.c, y60Var.c) && ghf.a(b(), y60Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = wz8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return y40.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        qz qzVar = this.a;
        hkf.l(parcel, 2, qzVar == null ? null : qzVar.a);
        hkf.a(parcel, 3, this.b);
        vuc vucVar = this.c;
        hkf.l(parcel, 4, vucVar == null ? null : vucVar.a);
        kt9 b = b();
        hkf.l(parcel, 5, b != null ? b.a : null);
        hkf.s(parcel, r);
    }
}
