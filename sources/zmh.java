// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zmh extends e4 {
    public static final Parcelable.Creator<zmh> CREATOR = new vbh((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public zmh(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        c9i.s(parcel, r);
    }
}
