// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vo extends c4 {
    public static final Parcelable.Creator<vo> CREATOR = f41.b;
    public static final vo d;
    public final tr2 a;
    public final boolean b;
    public boolean c;

    static {
        vo voVar = new vo(null, false);
        voVar.c = false;
        d = voVar;
    }

    public vo(tr2 tr2Var, boolean z) {
        this.a = tr2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vo)) {
            return false;
        }
        vo voVar = (vo) obj;
        return p1f.a(this.a, voVar.a) && this.c == voVar.c && this.b == voVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return x07.o("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        v4f.s(parcel, r);
    }
}
