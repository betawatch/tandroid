// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w70 extends x70 {
    public static final Parcelable.Creator<w70> CREATOR = new w8f((byte) 25);
    public final qb4 a;
    public final String b;
    public final int c;

    public w70(int i, int i2, String str) {
        try {
            this.a = qb4.a(i);
            this.b = str;
            this.c = i2;
        } catch (pb4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        return lif.a(this.a, w70Var.a) && lif.a(this.b, w70Var.b) && lif.a(Integer.valueOf(this.c), Integer.valueOf(w70Var.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        x3e x3eVar = new x3e(getClass().getSimpleName(), (byte) 2);
        String valueOf = String.valueOf((int) this.a.a);
        a4e a4eVar = new a4e((byte) 1);
        ((x3e) x3eVar.d).d = a4eVar;
        x3eVar.d = a4eVar;
        a4eVar.c = valueOf;
        a4eVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            x3eVar.b(str, "errorMessage");
        }
        return x3eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        byte b = this.a.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(b);
        nlf.l(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
