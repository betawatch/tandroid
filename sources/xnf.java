// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xnf extends BasePendingResult {
    public hde o;
    public final boolean p;
    public final /* synthetic */ gq9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xnf(gq9 gq9Var, boolean z) {
        super(null);
        this.q = gq9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ ru9 d(Status status) {
        return new gnf(status, (byte) 1);
    }

    public abstract void n();

    public final rjf o() {
        hde hdeVar = this.o;
        if (hdeVar != null) {
            return hdeVar;
        }
        hde hdeVar2 = new hde((Object) this, (byte) 8);
        this.o = hdeVar2;
        return hdeVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw cz6.k(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((fq9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (zif unused) {
            a(new gnf(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
