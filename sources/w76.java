// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w76 extends c4 {
    public static final Parcelable.Creator<w76> CREATOR = new bnd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final m53 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w76() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = af1.a;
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
        if (!(obj instanceof w76)) {
            return false;
        }
        w76 w76Var = (w76) obj;
        return this.a == w76Var.a && af1.d(this.b, w76Var.b) && this.c == w76Var.c && af1.d(this.d, w76Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.l(parcel, 3, this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.k(parcel, 5, this.d, i);
        i7f.s(parcel, r);
    }

    public w76(boolean z, String str, boolean z2, m53 m53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = m53Var;
    }
}
