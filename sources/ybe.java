// default package

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ybe extends c4 {
    public static final Parcelable.Creator<ybe> CREATOR = new i5e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public ybe(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i | 1);
        m9f.s(parcel, r);
    }
}
