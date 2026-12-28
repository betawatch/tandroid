// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zu9 extends c4 {
    public static final Parcelable.Creator<zu9> CREATOR = new f7g(17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public zu9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        wwh.s(parcel, r);
    }
}
