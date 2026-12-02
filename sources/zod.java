// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class zod extends BasePendingResult {
    public v59 o;
    public final boolean p;
    public final /* synthetic */ ff9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zod(ff9 ff9Var, boolean z) {
        super(null);
        this.q = ff9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ tj9 d(Status status) {
        return new iod(status, (byte) 1);
    }

    public abstract void n();

    public final rkd o() {
        v59 v59Var = this.o;
        if (v59Var != null) {
            return v59Var;
        }
        v59 v59Var2 = new v59(this, (byte) 26);
        this.o = v59Var2;
        return v59Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw ny6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((ef9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (xjd unused) {
            a(new iod(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
