// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w3c extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new w3c());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        x3c x3cVar = (x3c) view;
        boolean z2 = false;
        if (tacVar.s) {
            x3cVar.f();
        } else {
            Object obj = tacVar.H;
            if (obj == null) {
                if (tacVar.d == -2) {
                    x3cVar.c();
                } else {
                    x3cVar.d((tacVar.z & 1) != 0, tacVar.r, tacVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = tacVar.J;
                long j = tacVar.y;
                if (z3) {
                    x3cVar.b(j, (TLRPC.TL_forumTopic) obj, tacVar.e);
                } else {
                    x3cVar.g(j, (TLRPC.TL_forumTopic) obj, tacVar.e);
                }
            }
        }
        x3cVar.M = svd.a(tacVar.z, 8) ? gl.M(10.0f) : 0;
        if (hccVar != null && hccVar.k3 && x3cVar.s) {
            z2 = true;
        }
        x3cVar.setReorder(z2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new x3c(i, kqbVar, context);
    }
}
