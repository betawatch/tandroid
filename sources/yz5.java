// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yz5 extends c4 {
    public static final Parcelable.Creator<yz5> CREATOR = new iff((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.h(parcel, 2, this.a);
        c9f.l(parcel, 4, this.b);
        c9f.l(parcel, 5, this.c);
        c9f.h(parcel, 6, this.d);
        boolean z = this.e;
        c9f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.l(parcel, 8, this.f);
        c9f.s(parcel, r);
    }
}
