// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vr5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public vr5(float f, int i, String str, String str2) {
        int i2 = zpe.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vr5)) {
            return false;
        }
        vr5 vr5Var = (vr5) obj;
        return m4f.a(this.a, vr5Var.a) && Float.compare(this.b, vr5Var.b) == 0 && this.c == vr5Var.c && m4f.a(this.d, vr5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        z0e z0eVar = new z0e(vr5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        kv9 kv9Var = new kv9(b, z);
        ((kv9) z0eVar.d).d = kv9Var;
        z0eVar.d = kv9Var;
        kv9Var.c = this.a;
        kv9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        dpd dpdVar = new dpd(b, z);
        ((kv9) z0eVar.d).d = dpdVar;
        z0eVar.d = dpdVar;
        dpdVar.c = valueOf;
        dpdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        dpd dpdVar2 = new dpd(b, z);
        ((kv9) z0eVar.d).d = dpdVar2;
        dpdVar2.c = valueOf2;
        dpdVar2.b = "index";
        kv9 kv9Var2 = new kv9(b, z);
        dpdVar2.d = kv9Var2;
        z0eVar.d = kv9Var2;
        kv9Var2.c = this.d;
        kv9Var2.b = "mid";
        return z0eVar.toString();
    }
}
