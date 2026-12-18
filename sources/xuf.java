// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xuf extends c4 implements eu9 {
    public static final Parcelable.Creator<xuf> CREATOR = new cqf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // eu9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.p(parcel, 2, this.b);
        hkf.m(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
