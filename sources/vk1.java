// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vk1 extends rp5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final rp5[] f;

    public vk1(String str, boolean z, boolean z2, String[] strArr, rp5[] rp5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = rp5VarArr;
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
