// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y0f extends g4a {
    public final /* synthetic */ g1f f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0f(g1f g1fVar, Context context, wie wieVar) {
        super(context, 14.0f, wieVar);
        this.f = g1fVar;
    }

    @Override // g4a
    public final void a(String str) {
        zcb zcbVar = this.f.w;
        ycb ycbVar = zcbVar.W;
        int i = zcbVar.c;
        if (zcbVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(zcbVar.R, true);
            zcbVar.R = 0;
        }
        if (zcbVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(zcbVar.S, true);
            zcbVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            zcbVar.V = null;
            zcbVar.J.clear();
            zcbVar.M.clear();
            zcbVar.I.clear();
            zcbVar.e.p(false);
            zcbVar.f();
        } else {
            zcbVar.V = str.toLowerCase();
        }
        nm.r(ycbVar);
        nm.i3(ycbVar, 300L);
    }
}
