// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class wsd extends BasePendingResult {
    public rid o;
    public final boolean p;
    public final /* synthetic */ ri9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wsd(ri9 ri9Var, boolean z) {
        super(null);
        this.q = ri9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ an9 d(Status status) {
        return new fsd(status, (byte) 1);
    }

    public abstract void n();

    public final pod o() {
        rid ridVar = this.o;
        if (ridVar != null) {
            return ridVar;
        }
        rid ridVar2 = new rid((Object) this, (byte) 3);
        this.o = ridVar2;
        return ridVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw a37.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((qi9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (wnd unused) {
            a(new fsd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
