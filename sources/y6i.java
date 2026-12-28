// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y6i extends c4 implements km9 {
    public static final Parcelable.Creator<y6i> CREATOR = new d2i(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // km9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.p(parcel, 2, this.b);
        wwh.m(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
