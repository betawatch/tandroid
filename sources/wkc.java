// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wkc extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new wkc());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        xkc xkcVar = (xkc) view;
        boolean z2 = false;
        if (yrcVar.s) {
            xkcVar.e();
        } else {
            Object obj = yrcVar.H;
            if (obj == null) {
                if (yrcVar.C == -2) {
                    xkcVar.b(yrcVar.r, yrcVar.e);
                } else {
                    xkcVar.c((yrcVar.z & 1) != 0, yrcVar.r, yrcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (yrcVar.J) {
                    xkcVar.a(yrcVar.y, (TLRPC.TL_forumTopic) obj, yrcVar.e);
                } else {
                    xkcVar.f((TLRPC.TL_forumTopic) obj, yrcVar.e);
                }
            }
        }
        if (ptcVar != null && ptcVar.n3 && xkcVar.I) {
            z2 = true;
        }
        xkcVar.setReorder(z2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new xkc(i, z6cVar, context);
    }
}
