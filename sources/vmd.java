// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vmd extends c4 {
    public static final Parcelable.Creator<vmd> CREATOR = new dkd(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public vmd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        c9f.s(parcel, r);
    }
}
