// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x3e extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new x3e());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        y3e y3eVar = (y3e) view;
        boolean z2 = false;
        if (zaeVar.s) {
            y3eVar.e();
        } else {
            Object obj = zaeVar.H;
            if (obj == null) {
                if (zaeVar.C == -2) {
                    y3eVar.b(zaeVar.r, zaeVar.e);
                } else {
                    y3eVar.c((zaeVar.z & 1) != 0, zaeVar.r, zaeVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (zaeVar.J) {
                    y3eVar.a(zaeVar.y, (TLRPC.TL_forumTopic) obj, zaeVar.e);
                } else {
                    y3eVar.f((TLRPC.TL_forumTopic) obj, zaeVar.e);
                }
            }
        }
        if (qceVar != null && qceVar.n3 && y3eVar.I) {
            z2 = true;
        }
        y3eVar.setReorder(z2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new y3e(i, bqdVar, context);
    }
}
