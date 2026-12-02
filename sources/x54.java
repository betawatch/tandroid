// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum x54 implements Parcelable {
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

    public static final Parcelable.Creator<x54> CREATOR = new fqf(7);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    x54(int i) {
        this.a = i;
    }

    public static x54 a(int i) {
        for (x54 x54Var : values()) {
            if (i == x54Var.a) {
                return x54Var;
            }
        }
        Locale locale = Locale.US;
        throw new w54(nf4.o(i, "Error code ", " is not supported"));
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
