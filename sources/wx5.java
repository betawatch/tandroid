// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wx5 extends y1 {
    public final vx5 a = new vx5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public wx5(int i) {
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
    public final sk0 e() {
        return this.a;
    }

    @Override // y1
    public final tl2 h(tq3 tq3Var) {
        int i;
        int i2 = tq3Var.e;
        String str = tq3Var.a;
        int length = str.length();
        if (tq3Var.g < 4) {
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
            if (i == i4 && c1f.b(' ', str, i2 + i4, length) == length) {
                return new tl2(-1, -1, true);
            }
        }
        return tl2.a(tq3Var.b);
    }
}
