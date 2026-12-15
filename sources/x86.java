// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x86 extends c4 {
    public static final Parcelable.Creator<x86> CREATOR = new hpd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final a63 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x86() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = ef1.a;
        StringBuilder sb = new StringBuilder(20);
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb.append('-');
            sb.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb.append('-');
            sb.append(variant);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x86)) {
            return false;
        }
        x86 x86Var = (x86) obj;
        return this.a == x86Var.a && ef1.d(this.b, x86Var.b) && this.c == x86Var.c && ef1.d(this.d, x86Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.l(parcel, 3, this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.k(parcel, 5, this.d, i);
        q9f.s(parcel, r);
    }

    public x86(boolean z, String str, boolean z2, a63 a63Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = a63Var;
    }
}
