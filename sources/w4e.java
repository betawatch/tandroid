// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class w4e extends BasePendingResult {
    public awd o;
    public final boolean p;
    public final /* synthetic */ lq9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4e(lq9 lq9Var, boolean z) {
        super(null);
        this.q = lq9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ vu9 d(Status status) {
        return new f4e(status, (byte) 1);
    }

    public abstract void n();

    public final q0e o() {
        awd awdVar = this.o;
        if (awdVar != null) {
            return awdVar;
        }
        awd awdVar2 = new awd((Object) this, (byte) 2);
        this.o = awdVar2;
        return awdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw jz6.k(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((kq9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (yzd unused) {
            a(new f4e(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
