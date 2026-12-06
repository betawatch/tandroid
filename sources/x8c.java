// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x8c extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new x8c());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        y8c y8cVar = (y8c) view;
        boolean z2 = false;
        if (yfcVar.s) {
            y8cVar.f();
        } else {
            Object obj = yfcVar.H;
            if (obj == null) {
                if (yfcVar.d == -2) {
                    y8cVar.c();
                } else {
                    y8cVar.d((yfcVar.z & 1) != 0, yfcVar.r, yfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = yfcVar.J;
                long j = yfcVar.y;
                if (z3) {
                    y8cVar.b(j, (TLRPC.TL_forumTopic) obj, yfcVar.e);
                } else {
                    y8cVar.g(j, (TLRPC.TL_forumTopic) obj, yfcVar.e);
                }
            }
        }
        y8cVar.M = v1e.a(yfcVar.z, 8) ? ul.M(10.0f) : 0;
        if (mhcVar != null && mhcVar.l3 && y8cVar.s) {
            z2 = true;
        }
        y8cVar.setReorder(z2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new y8c(i, nvbVar, context);
    }
}
