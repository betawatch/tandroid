// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xm7 extends c4 {
    public static final Parcelable.Creator<xm7> CREATOR = new e37((byte) 29);
    public final boolean a;
    public final int b;

    public xm7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.s(parcel, r);
    }
}
