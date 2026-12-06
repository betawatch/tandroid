// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x61 implements Parcelable {
    public static final Parcelable.Creator<x61> CREATOR = new fdf(15);
    public final yj a;

    public x61(yj yjVar) {
        this.a = yjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x61 a(int i) {
        h99 h99Var;
        if (i == -262) {
            h99Var = h99.b;
        } else {
            h99[] values = h99.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (ev3 ev3Var : ev3.values()) {
                        if (ev3Var.a == i) {
                            h99Var = ev3Var;
                        }
                    }
                    throw new w61(xg4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                h99 h99Var2 = values[i2];
                if (h99Var2.a == i) {
                    h99Var = h99Var2;
                    break;
                }
                i2++;
            }
        }
        return new x61(h99Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof x61) && this.a.a() == ((x61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return xg4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
