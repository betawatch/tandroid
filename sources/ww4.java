// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ww4 {
    public final byte a;
    public final int b;
    public final String c;
    public final zv4 d;
    public zv4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public ww4(int i, int i2, String str, zv4 zv4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = zv4Var;
        this.e = new zv4[Math.max(1, i3)];
    }

    public final void a(zv4 zv4Var) {
        if (zv4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        zv4[] zv4VarArr = this.e;
        if (i == zv4VarArr.length) {
            zv4VarArr = (zv4[]) Arrays.copyOf(zv4VarArr, i << 1);
            this.e = zv4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        zv4VarArr[i2] = zv4Var;
    }

    public final wv4 b(boolean z) {
        zv4[] zv4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            zv4[] zv4VarArr2 = this.e;
            zv4VarArr = i3 == zv4VarArr2.length ? zv4VarArr2 : (zv4[]) Arrays.copyOf(zv4VarArr2, i3);
        } else {
            zv4[] zv4VarArr3 = this.e;
            zv4VarArr = yw4.e(zv4VarArr3, i, zv4VarArr3, i, i2);
        }
        return new wv4(this.a, this.b, this.c, this.d, zv4VarArr);
    }
}
