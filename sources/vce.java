// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vce extends c4 {
    public static final Parcelable.Creator<vce> CREATOR = new u8e((byte) 12);
    public final int a;
    public final boolean b;

    public vce(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        ucf.s(parcel, r);
    }
}
