// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y3g extends c4 {
    public static final Parcelable.Creator<y3g> CREATOR = new a7g((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static y3g b(z63 z63Var) {
        y3g y3gVar = new y3g();
        lf0 lf0Var = (lf0) z63Var.b;
        y3gVar.a = lf0Var.a;
        y3gVar.b = lf0Var.b;
        y3gVar.e = lf0Var.c;
        y3gVar.c = 0;
        y3gVar.d = 0L;
        return y3gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        nlf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        nlf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        nlf.s(parcel, r);
    }
}
