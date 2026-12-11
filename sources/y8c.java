// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8c implements za4, vkc, wkc {
    public final /* synthetic */ r9c a;

    public /* synthetic */ y8c(r9c r9cVar) {
        this.a = r9cVar;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        r9c r9cVar = this.a;
        boolean z = false;
        if (!r9cVar.K.l3 && !r9cVar.y.l3) {
            Object obj = ggcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = r9cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ggc ggcVar = (ggc) obj;
        r9c r9cVar = this.a;
        if (r9cVar.n) {
            qkc qkcVar = r9cVar.j0;
            if (qkcVar != null) {
                qkcVar.a(Long.valueOf(ggcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (ggcVar.C == -2) {
            Runnable runnable = r9cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        qkc qkcVar2 = r9cVar.h0;
        if (qkcVar2 != null) {
            qkcVar2.a(Integer.valueOf(ggcVar.d), Boolean.FALSE);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.e();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
