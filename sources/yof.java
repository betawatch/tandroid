// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yof extends c4 {
    public static final Parcelable.Creator<yof> CREATOR = new uff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final r1f c;

    public yof(int i, ArrayList arrayList, r1f r1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = r1fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.p(parcel, 2, this.b);
        o9f.k(parcel, 3, this.c, i);
        o9f.s(parcel, r);
    }
}
