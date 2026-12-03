// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wid extends c4 {
    public static final Parcelable.Creator<wid> CREATOR = new egd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public wid(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
