// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yod extends c4 implements Parcelable {
    public static final Parcelable.Creator<yod> CREATOR = new ujd(25);
    public final String a;
    public final String b;
    public final String c;

    public yod(String str, String str2, String str3) {
        w1f.h(str);
        this.a = str;
        w1f.h(str2);
        this.b = str2;
        w1f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yod)) {
            return false;
        }
        yod yodVar = (yod) obj;
        return this.a.equals(yodVar.a) && r0f.a(yodVar.b, this.b) && r0f.a(yodVar.c, this.c);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length > 25) {
            trim = trim.substring(0, 10) + "..." + trim.substring(length - 10, length) + "::" + i;
        }
        return m00.k(nsb.m("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
