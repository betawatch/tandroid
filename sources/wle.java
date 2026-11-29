// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wle extends c4 {
    public static final Parcelable.Creator<wle> CREATOR = new q6e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public wle(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        m1f.p(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
