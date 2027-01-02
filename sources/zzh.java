// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzh extends e4 {
    public static final Parcelable.Creator<zzh> CREATOR = new tuh((byte) 17);
    public Bundle a;
    public a94[] b;
    public int c;
    public ms2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.b(parcel, 1, this.a);
        c9i.o(parcel, 2, this.b, i);
        int i2 = this.c;
        c9i.q(parcel, 3, 4);
        parcel.writeInt(i2);
        c9i.k(parcel, 4, this.d, i);
        c9i.s(parcel, r);
    }
}
