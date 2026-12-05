// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vgd implements ko {
    public static final vgd c;
    public final boolean a;
    public final String b;

    static {
        dkb dkbVar = new dkb((byte) 12, false);
        dkbVar.b = Boolean.FALSE;
        c = new vgd(dkbVar);
    }

    public vgd(dkb dkbVar) {
        this.a = ((Boolean) dkbVar.b).booleanValue();
        this.b = (String) dkbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vgd)) {
            return false;
        }
        vgd vgdVar = (vgd) obj;
        return k3f.a(null, null) && this.a == vgdVar.a && k3f.a(this.b, vgdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
