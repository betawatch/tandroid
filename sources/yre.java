// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yre extends c4 {
    public static final Parcelable.Creator<yre> CREATOR = new zre((byte) 6);
    public final byte[] a;

    public yre(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
