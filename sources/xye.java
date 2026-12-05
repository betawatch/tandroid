// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xye extends c4 {
    public static final Parcelable.Creator<xye> CREATOR = new obe((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public xye(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && xye.class == obj.getClass()) {
            xye xyeVar = (xye) obj;
            if (this.b == xyeVar.b && this.c == xyeVar.c && ((str = this.a) == (obj2 = xyeVar.a) || (str != null && str.equals(obj2)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return a10.k(zt2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
