// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vk6 extends c4 {
    public static final Parcelable.Creator<vk6> CREATOR = new zyf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public vk6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.s(parcel, r);
    }
}
