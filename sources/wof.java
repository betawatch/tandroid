// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wof extends c4 {
    public static final Parcelable.Creator<wof> CREATOR = new i9f((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public wof(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        this.a = fArr;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.h = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = u2f.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            u2f.s(parcel, r2);
        }
        u2f.k(parcel, 2, this.b, i);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u2f.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        u2f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        u2f.s(parcel, r);
    }
}
