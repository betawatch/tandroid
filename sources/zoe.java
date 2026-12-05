// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zoe extends c4 {
    public static final Parcelable.Creator<zoe> CREATOR = new obe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public zoe(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        q6f.l(parcel, 4, this.a);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
