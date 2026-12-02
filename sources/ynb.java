// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ynb extends ViewGroup.MarginLayoutParams {
    public aob a;
    public aob b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ynb() {
        super(-2, -2);
        aob aobVar = aob.e;
        this.a = aobVar;
        this.b = aobVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = aobVar;
        this.b = aobVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ynb.class != obj.getClass()) {
            return false;
        }
        ynb ynbVar = (ynb) obj;
        return this.b.equals(ynbVar.b) && this.a.equals(ynbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
