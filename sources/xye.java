// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xye implements lc4, sbf, tbf {
    public final /* synthetic */ rze a;

    public /* synthetic */ xye(rze rzeVar) {
        this.a = rzeVar;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.e();
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        rze rzeVar = this.a;
        boolean z = false;
        if (!rzeVar.N.n3 && !rzeVar.y.n3) {
            Object obj = v6fVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = rzeVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        v6f v6fVar = (v6f) obj;
        rze rzeVar = this.a;
        if (rzeVar.n) {
            nbf nbfVar = rzeVar.m0;
            if (nbfVar != null) {
                nbfVar.a(Long.valueOf(v6fVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (v6fVar.C == -2) {
            Runnable runnable = rzeVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        nbf nbfVar2 = rzeVar.k0;
        if (nbfVar2 != null) {
            nbfVar2.a(Integer.valueOf(v6fVar.d), Boolean.FALSE);
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
