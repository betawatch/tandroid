// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wcc extends c4 {
    public static final Parcelable.Creator<wcc> CREATOR = new qkd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        q9f.l(parcel, 2, this.b);
        q9f.l(parcel, 3, this.c);
        q9f.s(parcel, r);
    }
}
