// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class znd extends BasePendingResult {
    public ru8 o;
    public final boolean p;
    public final /* synthetic */ pe9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public znd(pe9 pe9Var, boolean z) {
        super(null);
        this.q = pe9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ dj9 d(Status status) {
        return new ind(status, (byte) 1);
    }

    public abstract void n();

    public final rjd o() {
        ru8 ru8Var = this.o;
        if (ru8Var != null) {
            return ru8Var;
        }
        ru8 ru8Var2 = new ru8(this, (byte) 29);
        this.o = ru8Var2;
        return ru8Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw rw6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((oe9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (yid unused) {
            a(new ind(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
