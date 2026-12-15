// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zde extends c4 {
    public static final Parcelable.Creator<zde> CREATOR = new y4e((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        c9f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        c9f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        c9f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        c9f.s(parcel, r);
    }
}
