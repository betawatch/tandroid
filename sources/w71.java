// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w71 implements Parcelable {
    public static final Parcelable.Creator<w71> CREATOR = new cqf((byte) 15);
    public final fk a;

    public w71(fk fkVar) {
        this.a = fkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static w71 a(int i) {
        fi9 fi9Var;
        if (i == -262) {
            fi9Var = fi9.b;
        } else {
            fi9[] values = fi9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (ky3 ky3Var : ky3.values()) {
                        if (ky3Var.a == i) {
                            fi9Var = ky3Var;
                        }
                    }
                    throw new v71(nk4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                fi9 fi9Var2 = values[i2];
                if (fi9Var2.a == i) {
                    fi9Var = fi9Var2;
                    break;
                }
                i2++;
            }
        }
        return new w71(fi9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w71) && this.a.a() == ((w71) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ny6.m("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
