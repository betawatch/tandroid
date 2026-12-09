// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ype extends c4 {
    public static final Parcelable.Creator<ype> CREATOR = new mce((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public ype(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        r7f.l(parcel, 4, this.a);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
