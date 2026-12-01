// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class znb {
    public static final znb e = new znb(false, new wnb(TLObject.FLAG_31, -2147483647), cob.U, 0.0f);
    public final boolean a;
    public final wnb b;
    public final onb c;
    public final float d;

    public znb(boolean z, wnb wnbVar, onb onbVar, float f) {
        this.a = z;
        this.b = wnbVar;
        this.c = onbVar;
        this.d = f;
    }

    public final onb a(boolean z) {
        onb onbVar = cob.U;
        onb onbVar2 = this.c;
        return onbVar2 != onbVar ? onbVar2 : this.d == 0.0f ? z ? cob.V : cob.W : cob.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || znb.class != obj.getClass()) {
            return false;
        }
        znb znbVar = (znb) obj;
        return this.c.equals(znbVar.c) && this.b.equals(znbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
