// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ys7 {
    public final ws7[] a;
    public final long b;

    public ys7(List list) {
        this((ws7[]) list.toArray(new ws7[0]));
    }

    public final ys7 a(ws7... ws7VarArr) {
        if (ws7VarArr.length == 0) {
            return this;
        }
        String str = ufe.a;
        ws7[] ws7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(ws7VarArr2, ws7VarArr2.length + ws7VarArr.length);
        System.arraycopy(ws7VarArr, 0, copyOf, ws7VarArr2.length, ws7VarArr.length);
        return new ys7(this.b, (ws7[]) copyOf);
    }

    public final ys7 b(ys7 ys7Var) {
        return ys7Var == null ? this : a(ys7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ys7.class == obj.getClass()) {
            ys7 ys7Var = (ys7) obj;
            if (Arrays.equals(this.a, ys7Var.a) && this.b == ys7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return czg.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : cz6.m(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public ys7(long j, ws7... ws7VarArr) {
        this.b = j;
        this.a = ws7VarArr;
    }

    public ys7(ws7... ws7VarArr) {
        this(-9223372036854775807L, ws7VarArr);
    }
}
