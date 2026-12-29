// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ybi extends c4 {
    public static final Parcelable.Creator<ybi> CREATOR = new w5i((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public ybi(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        n0i.l(parcel, 3, this.c);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
