// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xa8 extends c4 {
    public static final Parcelable.Creator<xa8> CREATOR = new rid((byte) 15);
    public int a;
    public Bundle b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        r7f.b(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
