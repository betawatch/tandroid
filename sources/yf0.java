// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yf0 extends ow5 {
    public static final Pattern e = ht6.m;

    @Override // ow5
    public final rq6 b() {
        int i = this.d + 1;
        this.d = i;
        ht6 ht6Var = this.a;
        ht6Var.g = i;
        if (ht6Var.d() == '\n') {
            v54 v54Var = new v54((byte) 1);
            this.d++;
            return v54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                nie nieVar = new nie(str2.substring(i3, i3 + 1));
                this.d++;
                return nieVar;
            }
        }
        return e("\\");
    }

    @Override // ow5
    public final char c() {
        return '\\';
    }
}
