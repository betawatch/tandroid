// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xdd extends c4 {
    public static final Parcelable.Creator<xdd> CREATOR = new e37((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public xdd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
