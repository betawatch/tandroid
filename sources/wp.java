// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wp extends e4 {
    public static final Parcelable.Creator<wp> CREATOR = g41.b;
    public static final wp d;
    public final np2 a;
    public final boolean b;
    public boolean c;

    static {
        wp wpVar = new wp(null, false);
        wpVar.c = false;
        d = wpVar;
    }

    public wp(np2 np2Var, boolean z) {
        this.a = np2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wp)) {
            return false;
        }
        wp wpVar = (wp) obj;
        return y5i.a(this.a, wpVar.a) && this.c == wpVar.c && this.b == wpVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return tm6.r("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.s(parcel, r);
    }
}
