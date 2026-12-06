// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zhf extends c4 implements kl9 {
    public static final Parcelable.Creator<zhf> CREATOR = new fdf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // kl9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.p(parcel, 2, this.b);
        u6f.m(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
