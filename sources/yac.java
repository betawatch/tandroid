// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yac implements pb4, vmc, wmc {
    public final /* synthetic */ rbc a;

    public /* synthetic */ yac(rbc rbcVar) {
        this.a = rbcVar;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        rbc rbcVar = this.a;
        boolean z = false;
        if (!rbcVar.K.l3 && !rbcVar.y.l3) {
            Object obj = gicVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = rbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gic gicVar = (gic) obj;
        rbc rbcVar = this.a;
        if (rbcVar.n) {
            qmc qmcVar = rbcVar.j0;
            if (qmcVar != null) {
                qmcVar.a(Long.valueOf(gicVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (gicVar.C == -2) {
            Runnable runnable = rbcVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        qmc qmcVar2 = rbcVar.h0;
        if (qmcVar2 != null) {
            qmcVar2.a(Integer.valueOf(gicVar.d), Boolean.FALSE);
        }
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.e();
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
