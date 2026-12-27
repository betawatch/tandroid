// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yi4 extends x1 {
    public final xi4 a;
    public String b;
    public final StringBuilder c;

    public yi4(char c, int i, int i2) {
        xi4 xi4Var = new xi4();
        this.a = xi4Var;
        this.c = new StringBuilder();
        xi4Var.g = c;
        xi4Var.h = i;
        xi4Var.i = i2;
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // x1
    public final void d() {
        String a = pb4.a(this.b.trim());
        xi4 xi4Var = this.a;
        xi4Var.j = a;
        xi4Var.k = this.c.toString();
    }

    @Override // x1
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final yo2 h(bw3 bw3Var) {
        int i = bw3Var.e;
        int i2 = bw3Var.b;
        String str = bw3Var.a;
        int i3 = bw3Var.g;
        xi4 xi4Var = this.a;
        if (i3 < 4) {
            char c = xi4Var.g;
            int i4 = xi4Var.h;
            int b = x1h.b(c, str, i, str.length()) - i;
            if (b >= i4 && x1h.c(i + b, str.length(), str) == str.length()) {
                return new yo2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = xi4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return yo2.a(i2);
    }
}
