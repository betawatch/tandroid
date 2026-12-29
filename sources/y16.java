// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y16 extends x1 {
    public final x16 a = new x16();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public y16(int i) {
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
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final lm2 h(ct3 ct3Var) {
        int i;
        int i2 = ct3Var.e;
        String str = ct3Var.a;
        int length = str.length();
        if (ct3Var.g < 4) {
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
            if (i == i4 && cyh.b(' ', str, i2 + i4, length) == length) {
                return new lm2(-1, -1, true);
            }
        }
        return lm2.a(ct3Var.b);
    }
}
