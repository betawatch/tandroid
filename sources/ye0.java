// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ye0 extends yt5 {
    public static final Pattern e = qp6.m;

    @Override // yt5
    public final jn6 b() {
        int i = this.d + 1;
        this.d = i;
        qp6 qp6Var = this.a;
        qp6Var.g = i;
        if (qp6Var.d() == '\n') {
            t44 t44Var = new t44((byte) 1);
            this.d++;
            return t44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                bsb bsbVar = new bsb(str2.substring(i3, i3 + 1));
                this.d++;
                return bsbVar;
            }
        }
        return e("\\");
    }

    @Override // yt5
    public final char c() {
        return '\\';
    }
}
