// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum z44 implements Parcelable {
    b(9),
    c(11),
    d(18),
    e(19),
    f(20),
    h(23),
    n(27),
    r(28),
    s(29),
    w(30),
    x(35),
    y(36);

    public static final Parcelable.Creator<z44> CREATOR = new knf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    z44(int i) {
        this.a = i;
    }

    public static z44 a(int i) {
        for (z44 z44Var : values()) {
            if (i == z44Var.a) {
                return z44Var;
            }
        }
        Locale locale = Locale.US;
        throw new y44(me4.n(i, "Error code ", " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
