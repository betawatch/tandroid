// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xe0 extends pt5 {
    public static final Pattern e = ep6.m;

    @Override // pt5
    public final xm6 b() {
        int i = this.d + 1;
        this.d = i;
        ep6 ep6Var = this.a;
        ep6Var.g = i;
        if (ep6Var.d() == '\n') {
            s44 s44Var = new s44((byte) 1);
            this.d++;
            return s44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                nqb nqbVar = new nqb(str2.substring(i3, i3 + 1));
                this.d++;
                return nqbVar;
            }
        }
        return e("\\");
    }

    @Override // pt5
    public final char c() {
        return '\\';
    }
}
