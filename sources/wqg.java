// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wqg extends BasePendingResult {
    public abb o;
    public final boolean p;
    public final /* synthetic */ pa9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqg(pa9 pa9Var, boolean z) {
        super(null);
        this.q = pa9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ ve9 d(Status status) {
        return new fqg(status, (byte) 1);
    }

    public abstract void n();

    public final smg o() {
        abb abbVar = this.o;
        if (abbVar != null) {
            return abbVar;
        }
        abb abbVar2 = new abb((Object) this, (byte) 14);
        this.o = abbVar2;
        return abbVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw tm6.m(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((oa9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (amg unused) {
            a(new fqg(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
