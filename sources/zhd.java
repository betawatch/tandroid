// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zhd extends c4 {
    public static final Parcelable.Creator<zhd> CREATOR = new mtd((byte) 4);
    public final PointF[] a;
    public final int b;

    public zhd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.o(parcel, 2, this.a, i);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
