// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zh6 extends c4 {
    public static final Parcelable.Creator<zh6> CREATOR = new tsf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public zh6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.s(parcel, r);
    }
}
