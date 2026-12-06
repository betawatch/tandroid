// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yie extends c4 {
    public static final Parcelable.Creator<yie> CREATOR = new tbe(19);
    public final h5f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public yie(h5f[] h5fVarArr, String str, boolean z, Account account) {
        this.a = h5fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yie) {
            yie yieVar = (yie) obj;
            if (o3f.a(this.b, yieVar.b) && o3f.a(Boolean.valueOf(this.c), Boolean.valueOf(yieVar.c)) && o3f.a(this.d, yieVar.d) && Arrays.equals(this.a, yieVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.o(parcel, 1, this.a, i);
        u6f.l(parcel, 2, this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.k(parcel, 4, this.d, i);
        u6f.s(parcel, r);
    }
}
