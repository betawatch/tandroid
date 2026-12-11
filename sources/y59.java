// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y59 extends c4 {
    public static final Parcelable.Creator<y59> CREATOR = new jid((byte) 28);
    public final b69 a;
    public final c71 b;

    public y59(String str, int i) {
        f5f.h(str);
        try {
            this.a = b69.a(str);
            try {
                this.b = c71.a(i);
            } catch (b71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (a69 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y59)) {
            return false;
        }
        y59 y59Var = (y59) obj;
        return this.a.equals(y59Var.a) && this.b.equals(y59Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return j10.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        this.a.getClass();
        i7f.l(parcel, 2, "public-key");
        i7f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        i7f.s(parcel, r);
    }
}
