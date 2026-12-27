// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xx3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<xx3> CREATOR = new a61(15);
    public final wx3[] a;
    public int b;
    public final String c;
    public final int d;

    public xx3(Parcel parcel) {
        this.c = parcel.readString();
        wx3[] wx3VarArr = (wx3[]) parcel.createTypedArray(wx3.CREATOR);
        String str = ghe.a;
        this.a = wx3VarArr;
        this.d = wx3VarArr.length;
    }

    public final xx3 a(String str) {
        return Objects.equals(this.c, str) ? this : new xx3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        wx3 wx3Var = (wx3) obj;
        wx3 wx3Var2 = (wx3) obj2;
        UUID uuid = l81.b;
        return uuid.equals(wx3Var.b) ? uuid.equals(wx3Var2.b) ? 0 : 1 : wx3Var.b.compareTo(wx3Var2.b);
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
        if (obj != null && xx3.class == obj.getClass()) {
            xx3 xx3Var = (xx3) obj;
            if (Objects.equals(this.c, xx3Var.c) && Arrays.equals(this.a, xx3Var.a)) {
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

    public xx3(String str, boolean z, wx3... wx3VarArr) {
        this.c = str;
        wx3VarArr = z ? (wx3[]) wx3VarArr.clone() : wx3VarArr;
        this.a = wx3VarArr;
        this.d = wx3VarArr.length;
        Arrays.sort(wx3VarArr, this);
    }

    public xx3(String str, ArrayList arrayList) {
        this(str, false, (wx3[]) arrayList.toArray(new wx3[0]));
    }
}
