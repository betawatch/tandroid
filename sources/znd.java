// default package

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class znd extends c4 {
    public static final Parcelable.Creator<znd> CREATOR = new nzd((byte) 4);
    public final PointF[] a;
    public final int b;

    public znd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.o(parcel, 2, this.a, i);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        ucf.s(parcel, r);
    }
}
