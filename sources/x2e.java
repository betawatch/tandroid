// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x2e extends c4 {
    public static final Parcelable.Creator<x2e> CREATOR = new i5e((byte) 15);
    public final long a;
    public final xk5[] b;
    public final int c;
    public final boolean d;

    public x2e(long j, xk5[] xk5VarArr, int i, boolean z) {
        this.a = j;
        this.b = xk5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        m9f.o(parcel, 3, this.b, i);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m9f.s(parcel, r);
    }
}
