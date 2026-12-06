// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xpf extends c4 {
    public static final Parcelable.Creator<xpf> CREATOR = new zsf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static xpf b(uo3 uo3Var) {
        xpf xpfVar = new xpf();
        ud0 ud0Var = (ud0) uo3Var.b;
        xpfVar.a = ud0Var.a;
        xpfVar.b = ud0Var.b;
        xpfVar.e = ud0Var.c;
        xpfVar.c = 0;
        xpfVar.d = 0L;
        return xpfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        u6f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        u6f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        u6f.s(parcel, r);
    }
}
