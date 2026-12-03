// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wjc extends c4 {
    public static final Parcelable.Creator<wjc> CREATOR = new j17((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public wjc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wjc)) {
            return false;
        }
        wjc wjcVar = (wjc) obj;
        return this.a == wjcVar.a && pv5.a(this.b, wjcVar.b) && this.c == wjcVar.c;
    }

    public final int hashCode() {
        return wt2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 2, this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
