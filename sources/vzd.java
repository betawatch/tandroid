// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vzd {
    public final adf a;
    public final Boolean b;
    public final bkf c;

    public /* synthetic */ vzd(ewd ewdVar) {
        this.a = (adf) ewdVar.b;
        this.b = (Boolean) ewdVar.c;
        this.c = (bkf) ewdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vzd)) {
            return false;
        }
        vzd vzdVar = (vzd) obj;
        return txe.a(this.a, vzdVar.a) && txe.a(this.b, vzdVar.b) && txe.a(null, null) && txe.a(this.c, vzdVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
