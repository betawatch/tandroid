// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x76 extends x1 {
    public final w76 a = new w76();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public x76(int i) {
        this.c = i;
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // x1
    public final void d() {
        this.a.g = this.b.toString();
    }

    @Override // x1
    public final in0 e() {
        return this.a;
    }

    @Override // x1
    public final hp2 h(iw3 iw3Var) {
        int i;
        int i2 = iw3Var.e;
        String str = iw3Var.a;
        int length = str.length();
        if (iw3Var.g < 4) {
            int i3 = i2;
            while (true) {
                if (i3 >= length) {
                    i = length - i2;
                    break;
                }
                if ('$' != str.charAt(i3)) {
                    i = i3 - i2;
                    break;
                }
                i3++;
            }
            int i4 = this.c;
            if (i == i4 && ckf.b(' ', str, i2 + i4, length) == length) {
                return new hp2(-1, -1, true);
            }
        }
        return hp2.a(iw3Var.b);
    }
}
