// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z1c extends ViewGroup.MarginLayoutParams {
    public b2c a;
    public b2c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1c() {
        super(-2, -2);
        b2c b2cVar = b2c.e;
        this.a = b2cVar;
        this.b = b2cVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = b2cVar;
        this.b = b2cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z1c.class != obj.getClass()) {
            return false;
        }
        z1c z1cVar = (z1c) obj;
        return this.b.equals(z1cVar.b) && this.a.equals(z1cVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
