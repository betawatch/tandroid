// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xkg extends e4 {
    public static final Parcelable.Creator<xkg> CREATOR = new jig(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public xkg(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        c9i.s(parcel, r);
    }
}
