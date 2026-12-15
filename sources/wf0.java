// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new qkd(0);
    public int a;
    public String[] b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q9f.m(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
