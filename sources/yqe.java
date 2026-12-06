// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yqe extends c4 {
    public static final Parcelable.Creator<yqe> CREATOR = new tbe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public yqe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u6f.p(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
