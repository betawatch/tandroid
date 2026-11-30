// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yw5 extends y1 {
    public final xw5 a = new xw5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public yw5(int i) {
        this.c = i;
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // y1
    public final void d() {
        this.a.g = this.b.toString();
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        int i;
        int i2 = zp3Var.e;
        String str = zp3Var.a;
        int length = str.length();
        if (zp3Var.g < 4) {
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
            if (i == i4 && yze.b(' ', str, i2 + i4, length) == length) {
                return new al2(-1, -1, true);
            }
        }
        return al2.a(zp3Var.b);
    }
}
