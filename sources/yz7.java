// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yz7 extends k26 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // k26
    public final lw6 b() {
        this.d++;
        lw6 lw6Var = (lw6) this.b.d;
        if (lw6Var instanceof a5c) {
            a5c a5cVar = (a5c) lw6Var;
            if (a5cVar.g.endsWith(" ")) {
                String str = a5cVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    a5cVar.g = ax2.n(end, 0, str);
                }
                return end >= 2 ? new q94((byte) 1) : new q94((byte) 2);
            }
        }
        return new q94((byte) 2);
    }

    @Override // k26
    public final char c() {
        return '\n';
    }
}
