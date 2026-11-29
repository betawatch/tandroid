// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wde extends c4 {
    public static final Parcelable.Creator<wde> CREATOR = new q6e(19);
    public final f0f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public wde(f0f[] f0fVarArr, String str, boolean z, Account account) {
        this.a = f0fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wde) {
            wde wdeVar = (wde) obj;
            if (fye.a(this.b, wdeVar.b) && fye.a(Boolean.valueOf(this.c), Boolean.valueOf(wdeVar.c)) && fye.a(this.d, wdeVar.d) && Arrays.equals(this.a, wdeVar.a)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.o(parcel, 1, this.a, i);
        m1f.l(parcel, 2, this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.k(parcel, 4, this.d, i);
        m1f.s(parcel, r);
    }
}
