// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5c implements z94, qhc, rhc {
    public final /* synthetic */ o6c a;

    public /* synthetic */ w5c(o6c o6cVar) {
        this.a = o6cVar;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        o6c o6cVar = this.a;
        boolean z = false;
        if (!o6cVar.K.k3 && !o6cVar.y.k3) {
            Object obj = fdcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = o6cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        o6c o6cVar = this.a;
        if (o6cVar.n) {
            lhc lhcVar = o6cVar.j0;
            if (lhcVar != null) {
                lhcVar.a(Long.valueOf(fdcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (fdcVar.C == -2) {
            Runnable runnable = o6cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        lhc lhcVar2 = o6cVar.h0;
        if (lhcVar2 != null) {
            lhcVar2.a(Integer.valueOf(fdcVar.d), Boolean.FALSE);
        }
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.e();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
