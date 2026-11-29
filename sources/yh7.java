// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yh7 {
    public final wh7[] a;
    public final long b;

    public yh7(List list) {
        this((wh7[]) list.toArray(new wh7[0]));
    }

    public final yh7 a(wh7... wh7VarArr) {
        if (wh7VarArr.length == 0) {
            return this;
        }
        String str = ifc.a;
        wh7[] wh7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(wh7VarArr2, wh7VarArr2.length + wh7VarArr.length);
        System.arraycopy(wh7VarArr, 0, copyOf, wh7VarArr2.length, wh7VarArr.length);
        return new yh7(this.b, (wh7[]) copyOf);
    }

    public final yh7 b(yh7 yh7Var) {
        return yh7Var == null ? this : a(yh7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yh7.class == obj.getClass()) {
            yh7 yh7Var = (yh7) obj;
            if (Arrays.equals(this.a, yh7Var.a) && this.b == yh7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return dwe.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : ow6.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public yh7(long j, wh7... wh7VarArr) {
        this.b = j;
        this.a = wh7VarArr;
    }

    public yh7(wh7... wh7VarArr) {
        this(-9223372036854775807L, wh7VarArr);
    }
}
