// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
