// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xl7 {
    public final vl7[] a;
    public final long b;

    public xl7(List list) {
        this((vl7[]) list.toArray(new vl7[0]));
    }

    public final xl7 a(vl7... vl7VarArr) {
        if (vl7VarArr.length == 0) {
            return this;
        }
        String str = wkc.a;
        vl7[] vl7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(vl7VarArr2, vl7VarArr2.length + vl7VarArr.length);
        System.arraycopy(vl7VarArr, 0, copyOf, vl7VarArr2.length, vl7VarArr.length);
        return new xl7(this.b, (vl7[]) copyOf);
    }

    public final xl7 b(xl7 xl7Var) {
        return xl7Var == null ? this : a(xl7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xl7.class == obj.getClass()) {
            xl7 xl7Var = (xl7) obj;
            if (Arrays.equals(this.a, xl7Var.a) && this.b == xl7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return i2f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : j07.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public xl7(long j, vl7... vl7VarArr) {
        this.b = j;
        this.a = vl7VarArr;
    }

    public xl7(vl7... vl7VarArr) {
        this(-9223372036854775807L, vl7VarArr);
    }
}
