// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ynf extends c4 implements cp9 {
    public static final Parcelable.Creator<ynf> CREATOR = new ejf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // cp9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.p(parcel, 2, this.b);
        ucf.m(parcel, 3, this.c);
        ucf.s(parcel, r);
    }
}
