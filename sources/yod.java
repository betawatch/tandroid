// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class yod extends BasePendingResult {
    public u59 o;
    public final boolean p;
    public final /* synthetic */ ef9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yod(ef9 ef9Var, boolean z) {
        super(null);
        this.q = ef9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ sj9 d(Status status) {
        return new hod(status, (byte) 1);
    }

    public abstract void n();

    public final qkd o() {
        u59 u59Var = this.o;
        if (u59Var != null) {
            return u59Var;
        }
        u59 u59Var2 = new u59(this, (byte) 26);
        this.o = u59Var2;
        return u59Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw my6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((df9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (wjd unused) {
            a(new hod(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
