// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wp7 extends pt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // pt5
    public final xm6 b() {
        this.d++;
        xm6 xm6Var = (xm6) this.b.d;
        if (xm6Var instanceof nqb) {
            nqb nqbVar = (nqb) xm6Var;
            if (nqbVar.g.endsWith(" ")) {
                String str = nqbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    nqbVar.g = wt2.n(end, 0, str);
                }
                return end >= 2 ? new s44((byte) 1) : new s44((byte) 2);
            }
        }
        return new s44((byte) 2);
    }

    @Override // pt5
    public final char c() {
        return '\n';
    }
}
