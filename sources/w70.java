// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w70 extends c4 {
    public static final Parcelable.Creator<w70> CREATOR = new vbh(2);
    public final q00 a;
    public final Boolean b;
    public final ige c;
    public final wu9 d;

    public w70(String str, Boolean bool, String str2, String str3) {
        q00 a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = q00.a(str);
            } catch (eof | p00 | vu9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : ige.a(str2);
        this.d = str3 != null ? wu9.a(str3) : null;
    }

    public final wu9 b() {
        wu9 wu9Var = this.d;
        if (wu9Var == null) {
            wu9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return wu9.b;
                }
                return null;
            }
        }
        return wu9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        return a3h.a(this.a, w70Var.a) && a3h.a(this.b, w70Var.b) && a3h.a(this.c, w70Var.c) && a3h.a(b(), w70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = g19.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return w50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        q00 q00Var = this.a;
        g6h.l(parcel, 2, q00Var == null ? null : q00Var.a);
        g6h.a(parcel, 3, this.b);
        ige igeVar = this.c;
        g6h.l(parcel, 4, igeVar == null ? null : igeVar.a);
        wu9 b = b();
        g6h.l(parcel, 5, b != null ? b.a : null);
        g6h.s(parcel, r);
    }
}
