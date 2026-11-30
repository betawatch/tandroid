// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xrd extends c4 {
    public static final Parcelable.Creator<xrd> CREATOR = new opd((byte) 13);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public xrd(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u2f.s(parcel, r);
    }
}
