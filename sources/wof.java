// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wof extends c4 {
    public static final Parcelable.Creator<wof> CREATOR = new sff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final p1f c;

    public wof(int i, ArrayList arrayList, p1f p1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = p1fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.p(parcel, 2, this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.s(parcel, r);
    }
}
