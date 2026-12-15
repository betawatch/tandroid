// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ylf extends c4 {
    public static final Parcelable.Creator<ylf> CREATOR = new sff(11);
    public final float a;
    public final int b;

    public ylf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
