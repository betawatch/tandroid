// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xd1 extends e4 {
    public static final Parcelable.Creator<xd1> CREATOR = new w2h((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        int i2 = this.d;
        c9i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9i.k(parcel, 5, this.e, i);
        c9i.s(parcel, r);
    }
}
