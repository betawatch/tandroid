// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z69 extends c4 {
    public static final Parcelable.Creator<z69> CREATOR = new dkd(28);
    public final c79 a;
    public final f71 b;

    public z69(String str, int i) {
        z6f.h(str);
        try {
            this.a = c79.a(str);
            try {
                this.b = f71.a(i);
            } catch (e71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (b79 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z69)) {
            return false;
        }
        z69 z69Var = (z69) obj;
        return this.a.equals(z69Var.a) && this.b.equals(z69Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return o40.k("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        this.a.getClass();
        c9f.l(parcel, 2, "public-key");
        c9f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        c9f.s(parcel, r);
    }
}
