// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wx3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<wx3> CREATOR = new z51(15);
    public final vx3[] a;
    public int b;
    public final String c;
    public final int d;

    public wx3(Parcel parcel) {
        this.c = parcel.readString();
        vx3[] vx3VarArr = (vx3[]) parcel.createTypedArray(vx3.CREATOR);
        String str = ufe.a;
        this.a = vx3VarArr;
        this.d = vx3VarArr.length;
    }

    public final wx3 a(String str) {
        return Objects.equals(this.c, str) ? this : new wx3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        vx3 vx3Var = (vx3) obj;
        vx3 vx3Var2 = (vx3) obj2;
        UUID uuid = k81.b;
        return uuid.equals(vx3Var.b) ? uuid.equals(vx3Var2.b) ? 0 : 1 : vx3Var.b.compareTo(vx3Var2.b);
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
        if (obj != null && wx3.class == obj.getClass()) {
            wx3 wx3Var = (wx3) obj;
            if (Objects.equals(this.c, wx3Var.c) && Arrays.equals(this.a, wx3Var.a)) {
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

    public wx3(String str, boolean z, vx3... vx3VarArr) {
        this.c = str;
        vx3VarArr = z ? (vx3[]) vx3VarArr.clone() : vx3VarArr;
        this.a = vx3VarArr;
        this.d = vx3VarArr.length;
        Arrays.sort(vx3VarArr, this);
    }

    public wx3(String str, ArrayList arrayList) {
        this(str, false, (vx3[]) arrayList.toArray(new vx3[0]));
    }
}
