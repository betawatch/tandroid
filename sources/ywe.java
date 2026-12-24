// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ywe extends c4 {
    public static final Parcelable.Creator<ywe> CREATOR = new uhe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public ywe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        ucf.p(parcel, 4, this.c);
        ucf.s(parcel, r);
    }
}
