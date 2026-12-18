// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yjc extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new yjc());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        zjc zjcVar = (zjc) view;
        boolean z2 = false;
        if (zqcVar.s) {
            zjcVar.f();
        } else {
            Object obj = zqcVar.H;
            if (obj == null) {
                if (zqcVar.d == -2) {
                    zjcVar.c();
                } else {
                    zjcVar.d((zqcVar.z & 1) != 0, zqcVar.r, zqcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = zqcVar.J;
                long j = zqcVar.y;
                if (z3) {
                    zjcVar.b(j, (TLRPC.TL_forumTopic) obj, zqcVar.e);
                } else {
                    zjcVar.g(j, (TLRPC.TL_forumTopic) obj, zqcVar.e);
                }
            }
        }
        zjcVar.P = dfe.a(zqcVar.z, 8) ? cm.M(10.0f) : 0;
        if (qscVar != null && qscVar.o3 && zjcVar.s) {
            z2 = true;
        }
        zjcVar.setReorder(z2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new zjc(i, f6cVar, context);
    }
}
