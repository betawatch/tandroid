// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wi0 extends e4 {
    public static final Parcelable.Creator<wi0> CREATOR = new reg((byte) 19);
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final ArrayList f;
    public final boolean h;

    public wi0(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        c7i.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.a = z;
        if (z) {
            c7i.i(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.b = str;
        this.c = str2;
        this.d = z2;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f = arrayList2;
        this.e = str3;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wi0)) {
            return false;
        }
        wi0 wi0Var = (wi0) obj;
        return this.a == wi0Var.a && y5i.a(this.b, wi0Var.b) && y5i.a(this.c, wi0Var.c) && this.d == wi0Var.d && y5i.a(this.e, wi0Var.e) && y5i.a(this.f, wi0Var.f) && this.h == wi0Var.h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, this.c, Boolean.valueOf(this.d), this.e, this.f, Boolean.valueOf(this.h)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.l(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.l(parcel, 5, this.e);
        c9i.n(parcel, 6, this.f);
        c9i.q(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        c9i.s(parcel, r);
    }
}
