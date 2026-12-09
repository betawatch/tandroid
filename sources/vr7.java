// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vr7 extends jv5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // jv5
    public final vo6 b() {
        this.d++;
        vo6 vo6Var = (vo6) this.b.d;
        if (vo6Var instanceof etb) {
            etb etbVar = (etb) vo6Var;
            if (etbVar.g.endsWith(" ")) {
                String str = etbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    etbVar.g = lu2.m(end, 0, str);
                }
                return end >= 2 ? new b54((byte) 1) : new b54((byte) 2);
            }
        }
        return new b54((byte) 2);
    }

    @Override // jv5
    public final char c() {
        return '\n';
    }
}
