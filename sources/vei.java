// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vei extends c4 {
    public static final Parcelable.Creator<vei> CREATOR = new xhi((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static vei b(bl2 bl2Var) {
        vei veiVar = new vei();
        qe0 qe0Var = (qe0) bl2Var.b;
        veiVar.a = qe0Var.a;
        veiVar.b = qe0Var.b;
        veiVar.e = qe0Var.c;
        veiVar.c = 0;
        veiVar.d = 0L;
        return veiVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        wwh.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        wwh.q(parcel, 6, 4);
        parcel.writeInt(i5);
        wwh.s(parcel, r);
    }
}
