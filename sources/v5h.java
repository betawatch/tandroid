// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v5h {
    public final uii a;
    public final Boolean b;
    public final tpi c;

    public /* synthetic */ v5h(qqf qqfVar) {
        this.a = (uii) qqfVar.b;
        this.b = (Boolean) qqfVar.c;
        this.c = (tpi) qqfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v5h)) {
            return false;
        }
        v5h v5hVar = (v5h) obj;
        return t5i.a(this.a, v5hVar.a) && t5i.a(this.b, v5hVar.b) && t5i.a(null, null) && t5i.a(this.c, v5hVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
