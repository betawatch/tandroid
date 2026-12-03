// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wcd extends c4 {
    public static final Parcelable.Creator<wcd> CREATOR = new kcd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public wcd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 2, this.b);
        w4f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.s(parcel, r);
    }
}
