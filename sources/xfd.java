// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xfd extends c4 implements kl9 {
    public static final Parcelable.Creator<xfd> CREATOR = new eed((byte) 10);
    public final ArrayList a;
    public final String b;

    public xfd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // kl9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.n(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.s(parcel, r);
    }
}
