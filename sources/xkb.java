// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xkb implements Comparable, Parcelable {
    public static final Parcelable.Creator<xkb> CREATOR = new r37((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = t7f.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public xkb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        xkb xkbVar = (xkb) obj;
        int i = this.a - xkbVar.a;
        return (i == 0 && (i = this.b - xkbVar.b) == 0) ? this.c - xkbVar.c : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xkb.class == obj.getClass()) {
            xkb xkbVar = (xkb) obj;
            if (this.a == xkbVar.a && this.b == xkbVar.b && this.c == xkbVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        return this.a + "." + this.b + "." + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public xkb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
