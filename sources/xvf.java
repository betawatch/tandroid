// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xvf extends c4 {
    public static final Parcelable.Creator<xvf> CREATOR = new zyf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static xvf b(ue3 ue3Var) {
        xvf xvfVar = new xvf();
        ae0 ae0Var = (ae0) ue3Var.b;
        xvfVar.a = ae0Var.a;
        xvfVar.b = ae0Var.b;
        xvfVar.e = ae0Var.c;
        xvfVar.c = 0;
        xvfVar.d = 0L;
        return xvfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        ucf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        ucf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        ucf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        ucf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        ucf.s(parcel, r);
    }
}
