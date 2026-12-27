// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zf1 extends c4 {
    public static final Parcelable.Creator<zf1> CREATOR = new yzf((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.l(parcel, 2, this.b);
        s4h.l(parcel, 3, this.c);
        int i2 = this.d;
        s4h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        s4h.k(parcel, 5, this.e, i);
        s4h.s(parcel, r);
    }
}
