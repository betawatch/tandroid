// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yqh extends e4 {
    public static final Parcelable.Creator<yqh> CREATOR = new vbh((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public yqh(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        c9i.p(parcel, 4, this.c);
        c9i.s(parcel, r);
    }
}
