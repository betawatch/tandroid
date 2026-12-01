// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ynd extends BasePendingResult {
    public qu8 o;
    public final boolean p;
    public final /* synthetic */ oe9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ynd(oe9 oe9Var, boolean z) {
        super(null);
        this.q = oe9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ dj9 d(Status status) {
        return new hnd(status, (byte) 1);
    }

    public abstract void n();

    public final qjd o() {
        qu8 qu8Var = this.o;
        if (qu8Var != null) {
            return qu8Var;
        }
        qu8 qu8Var2 = new qu8(this, (byte) 29);
        this.o = qu8Var2;
        return qu8Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw sw6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((ne9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (xid unused) {
            a(new hnd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
