// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xsb extends ViewGroup.MarginLayoutParams {
    public zsb a;
    public zsb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xsb() {
        super(-2, -2);
        zsb zsbVar = zsb.e;
        this.a = zsbVar;
        this.b = zsbVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = zsbVar;
        this.b = zsbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xsb.class != obj.getClass()) {
            return false;
        }
        xsb xsbVar = (xsb) obj;
        return this.b.equals(xsbVar.b) && this.a.equals(xsbVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
