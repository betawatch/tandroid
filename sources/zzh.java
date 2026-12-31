// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzh extends e4 {
    public static final Parcelable.Creator<zzh> CREATOR = new avh((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public zzh(int i, int i2, float f, int i3) {
        if (i != 1) {
            qf6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(1);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
