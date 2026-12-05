// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ycd extends c4 {
    public static final Parcelable.Creator<ycd> CREATOR = new u17((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public ycd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
