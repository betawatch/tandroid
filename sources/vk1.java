// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vk1 extends qp5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final qp5[] f;

    public vk1(String str, boolean z, boolean z2, String[] strArr, qp5[] qp5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = qp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vk1.class != obj.getClass()) {
            return false;
        }
        vk1 vk1Var = (vk1) obj;
        return this.c == vk1Var.c && this.d == vk1Var.d && this.b.equals(vk1Var.b) && Arrays.equals(this.e, vk1Var.e) && Arrays.equals(this.f, vk1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
