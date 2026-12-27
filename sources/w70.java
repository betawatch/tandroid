// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w70 extends c4 {
    public static final Parcelable.Creator<w70> CREATOR = new gah(2);
    public final q00 a;
    public final Boolean b;
    public final wee c;
    public final xt9 d;

    public w70(String str, Boolean bool, String str2, String str3) {
        q00 a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = q00.a(str);
            } catch (p00 | pmf | wt9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : wee.a(str2);
        this.d = str3 != null ? xt9.a(str3) : null;
    }

    public final xt9 b() {
        xt9 xt9Var = this.d;
        if (xt9Var == null) {
            xt9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return xt9.b;
                }
                return null;
            }
        }
        return xt9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        return m1h.a(this.a, w70Var.a) && m1h.a(this.b, w70Var.b) && m1h.a(this.c, w70Var.c) && m1h.a(b(), w70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = g09.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return w50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        q00 q00Var = this.a;
        s4h.l(parcel, 2, q00Var == null ? null : q00Var.a);
        s4h.a(parcel, 3, this.b);
        wee weeVar = this.c;
        s4h.l(parcel, 4, weeVar == null ? null : weeVar.a);
        xt9 b = b();
        s4h.l(parcel, 5, b != null ? b.a : null);
        s4h.s(parcel, r);
    }
}
