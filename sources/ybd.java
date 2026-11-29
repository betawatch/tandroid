// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ybd implements xo {
    public static final ybd c;
    public final boolean a;
    public final String b;

    static {
        nmb nmbVar = new nmb((byte) 9, false);
        nmbVar.b = Boolean.FALSE;
        c = new ybd(nmbVar);
    }

    public ybd(nmb nmbVar) {
        this.a = ((Boolean) nmbVar.b).booleanValue();
        this.b = (String) nmbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ybd)) {
            return false;
        }
        ybd ybdVar = (ybd) obj;
        return fye.a(null, null) && this.a == ybdVar.a && fye.a(this.b, ybdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
