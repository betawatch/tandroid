// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new yse((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        int i2 = this.c;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        v4f.s(parcel, r);
    }
}
