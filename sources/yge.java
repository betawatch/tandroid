// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yge extends ViewGroup.MarginLayoutParams {
    public ahe a;
    public ahe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yge() {
        super(-2, -2);
        ahe aheVar = ahe.e;
        this.a = aheVar;
        this.b = aheVar;
        setMargins(TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31, TLObject.FLAG_31);
        this.a = aheVar;
        this.b = aheVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yge.class != obj.getClass()) {
            return false;
        }
        yge ygeVar = (yge) obj;
        return this.b.equals(ygeVar.b) && this.a.equals(ygeVar.a);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
