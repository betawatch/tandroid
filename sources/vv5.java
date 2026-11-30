// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vv5 extends y1 {
    public final uv5 a = new uv5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public vv5(int i) {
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
    public final zk2 h(wp3 wp3Var) {
        int i;
        int i2 = wp3Var.e;
        String str = wp3Var.a;
        int length = str.length();
        if (wp3Var.g < 4) {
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
            if (i == i4 && eye.b(' ', str, i2 + i4, length) == length) {
                return new zk2(-1, -1, true);
            }
        }
        return zk2.a(wp3Var.b);
    }
}
