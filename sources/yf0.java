// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yf0 extends mw5 {
    public static final Pattern e = as6.m;

    @Override // mw5
    public final wp6 b() {
        int i = this.d + 1;
        this.d = i;
        as6 as6Var = this.a;
        as6Var.g = i;
        if (as6Var.d() == '\n') {
            u54 u54Var = new u54((byte) 1);
            this.d++;
            return u54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                rfe rfeVar = new rfe(str2.substring(i3, i3 + 1));
                this.d++;
                return rfeVar;
            }
        }
        return e("\\");
    }

    @Override // mw5
    public final char c() {
        return '\\';
    }
}
