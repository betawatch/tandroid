// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yme extends c4 {
    public static final Parcelable.Creator<yme> CREATOR = new tbe((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public yme(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        u6f.s(parcel, r);
    }
}
