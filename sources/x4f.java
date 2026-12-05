// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x4f extends c4 {
    public static final Parcelable.Creator<x4f> CREATOR = new oue((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.s(parcel, r);
    }
}
