// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yt7 extends c4 {
    public static final Parcelable.Creator<yt7> CREATOR = new aa7((byte) 29);
    public final boolean a;
    public final int b;

    public yt7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.s(parcel, r);
    }
}
