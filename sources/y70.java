// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y70 extends c4 {
    public static final Parcelable.Creator<y70> CREATOR = new grf(2);
    public final s00 a;
    public final Boolean b;
    public final uvc c;
    public final bu9 d;

    public y70(String str, Boolean bool, String str2, String str3) {
        s00 a;
        if (str == null) {
            a = null;
        } else {
            try {
                a = s00.a(str);
            } catch (au9 | o3e | r00 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : uvc.a(str2);
        this.d = str3 != null ? bu9.a(str3) : null;
    }

    public final bu9 b() {
        bu9 bu9Var = this.d;
        if (bu9Var == null) {
            bu9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return bu9.b;
                }
                return null;
            }
        }
        return bu9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y70)) {
            return false;
        }
        y70 y70Var = (y70) obj;
        return lif.a(this.a, y70Var.a) && lif.a(this.b, y70Var.b) && lif.a(this.c, y70Var.c) && lif.a(b(), y70Var.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = k09.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return y50.k(p, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        s00 s00Var = this.a;
        nlf.l(parcel, 2, s00Var == null ? null : s00Var.a);
        nlf.a(parcel, 3, this.b);
        uvc uvcVar = this.c;
        nlf.l(parcel, 4, uvcVar == null ? null : uvcVar.a);
        bu9 b = b();
        nlf.l(parcel, 5, b != null ? b.a : null);
        nlf.s(parcel, r);
    }
}
