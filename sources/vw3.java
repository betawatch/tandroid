// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vw3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<vw3> CREATOR = new g51(15);
    public final uw3[] a;
    public int b;
    public final String c;
    public final int d;

    public vw3(Parcel parcel) {
        this.c = parcel.readString();
        uw3[] uw3VarArr = (uw3[]) parcel.createTypedArray(uw3.CREATOR);
        String str = ovc.a;
        this.a = uw3VarArr;
        this.d = uw3VarArr.length;
    }

    public final vw3 a(String str) {
        return Objects.equals(this.c, str) ? this : new vw3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        uw3 uw3Var = (uw3) obj;
        uw3 uw3Var2 = (uw3) obj2;
        UUID uuid = r71.b;
        return uuid.equals(uw3Var.b) ? uuid.equals(uw3Var2.b) ? 0 : 1 : uw3Var.b.compareTo(uw3Var2.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vw3.class == obj.getClass()) {
            vw3 vw3Var = (vw3) obj;
            if (Objects.equals(this.c, vw3Var.c) && Arrays.equals(this.a, vw3Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        String str = this.c;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        this.b = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public vw3(String str, boolean z, uw3... uw3VarArr) {
        this.c = str;
        uw3VarArr = z ? (uw3[]) uw3VarArr.clone() : uw3VarArr;
        this.a = uw3VarArr;
        this.d = uw3VarArr.length;
        Arrays.sort(uw3VarArr, this);
    }

    public vw3(String str, ArrayList arrayList) {
        this(str, false, (uw3[]) arrayList.toArray(new uw3[0]));
    }
}
