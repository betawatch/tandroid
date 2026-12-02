// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xac extends x0a {
    public final /* synthetic */ ibc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xac(ibc ibcVar, Context context, atb atbVar) {
        super(context, 14.0f, atbVar);
        this.f = ibcVar;
    }

    @Override // x0a
    public final void a(String str) {
        bab babVar = this.f.w;
        aab aabVar = babVar.T;
        int i = babVar.c;
        if (babVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(babVar.O, true);
            babVar.O = 0;
        }
        if (babVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(babVar.P, true);
            babVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            babVar.S = null;
            babVar.G.clear();
            babVar.J.clear();
            babVar.F.clear();
            babVar.e.b(false);
            babVar.f();
        } else {
            babVar.S = str.toLowerCase();
        }
        gl.r(aabVar);
        gl.e3(aabVar, 300L);
    }
}
