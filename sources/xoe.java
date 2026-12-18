// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xoe extends c4 {
    public static final Parcelable.Creator<xoe> CREATOR = new roe((byte) 12);
    public final q0f a;
    public final q0f b;

    public xoe(q0f q0fVar, q0f q0fVar2) {
        this.a = q0fVar;
        this.b = q0fVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xoe)) {
            return false;
        }
        xoe xoeVar = (xoe) obj;
        return ghf.a(this.a, xoeVar.a) && ghf.a(this.b, xoeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        q0f q0fVar = this.a;
        hkf.c(parcel, 1, q0fVar == null ? null : q0fVar.p());
        q0f q0fVar2 = this.b;
        hkf.c(parcel, 2, q0fVar2 != null ? q0fVar2.p() : null);
        hkf.s(parcel, r);
    }
}
