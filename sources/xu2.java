// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xu2 extends c4 {
    public static final Parcelable.Creator<xu2> CREATOR = new sjh((byte) 24);
    public final zu9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public xu2(zu9 zu9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = zu9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.g(parcel, 4, this.d);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        wwh.g(parcel, 6, this.f);
        wwh.s(parcel, r);
    }
}
