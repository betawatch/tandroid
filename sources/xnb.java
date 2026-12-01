// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xnb extends ViewGroup.MarginLayoutParams {
    public znb a;
    public znb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xnb() {
        super(-2, -2);
        znb znbVar = znb.e;
        this.a = znbVar;
        this.b = znbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = znbVar;
        this.b = znbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xnb.class != obj.getClass()) {
            return false;
        }
        xnb xnbVar = (xnb) obj;
        return this.b.equals(xnbVar.b) && this.a.equals(xnbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
