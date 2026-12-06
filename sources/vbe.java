// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vbe extends c4 {
    public static final Parcelable.Creator<vbe> CREATOR = new u2e((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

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
        boolean z = this.d;
        u6f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        u6f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        u6f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        u6f.s(parcel, r);
    }
}
