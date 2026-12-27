// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vph extends c4 {
    public static final Parcelable.Creator<vph> CREATOR = new gah((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public vph(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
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
        int r = s4h.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = s4h.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            s4h.s(parcel, r2);
        }
        s4h.k(parcel, 2, this.b, i);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        s4h.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        s4h.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        s4h.s(parcel, r);
    }
}
