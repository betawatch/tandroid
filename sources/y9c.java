// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y9c extends c4 {
    public static final Parcelable.Creator<y9c> CREATOR = new shd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        q6f.l(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
