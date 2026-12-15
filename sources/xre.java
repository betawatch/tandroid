// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xre extends c4 {
    public static final Parcelable.Creator<xre> CREATOR = new lee((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public xre(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        q9f.l(parcel, 4, this.a);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }
}
