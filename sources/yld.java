// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yld extends c4 implements cp9 {
    public static final Parcelable.Creator<yld> CREATOR = new fkd((byte) 10);
    public final ArrayList a;
    public final String b;

    public yld(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // cp9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.n(parcel, 1, this.a);
        ucf.l(parcel, 2, this.b);
        ucf.s(parcel, r);
    }
}
