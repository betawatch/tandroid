// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xe0 extends qt5 {
    public static final Pattern e = fp6.m;

    @Override // qt5
    public final ym6 b() {
        int i = this.d + 1;
        this.d = i;
        fp6 fp6Var = this.a;
        fp6Var.g = i;
        if (fp6Var.d() == '\n') {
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
                oqb oqbVar = new oqb(str2.substring(i3, i3 + 1));
                this.d++;
                return oqbVar;
            }
        }
        return e("\\");
    }

    @Override // qt5
    public final char c() {
        return '\\';
    }
}
