// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ymh extends c4 {
    public static final Parcelable.Creator<ymh> CREATOR = new bqh((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static ymh b(s63 s63Var) {
        ymh ymhVar = new ymh();
        jf0 jf0Var = (jf0) s63Var.b;
        ymhVar.a = jf0Var.a;
        ymhVar.b = jf0Var.b;
        ymhVar.e = jf0Var.c;
        ymhVar.c = 0;
        ymhVar.d = 0L;
        return ymhVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = this.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        s4h.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        s4h.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        s4h.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        s4h.q(parcel, 6, 4);
        parcel.writeInt(i5);
        s4h.s(parcel, r);
    }
}
