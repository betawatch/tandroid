// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xbh extends e4 {
    public static final Parcelable.Creator<xbh> CREATOR = new w2h((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = this.a;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        c9i.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        c9i.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        c9i.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        c9i.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        c9i.q(parcel, 7, 4);
        parcel.writeFloat(f);
        c9i.s(parcel, r);
    }
}
