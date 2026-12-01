// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
