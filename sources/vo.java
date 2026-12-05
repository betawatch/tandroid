// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        return k3f.a(this.a, voVar.a) && this.c == voVar.c && this.b == voVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return wx6.p("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.s(parcel, r);
    }
}
