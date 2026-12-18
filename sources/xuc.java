// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xuc extends yqc {
    static {
        yqc.h(new xuc());
    }

    public static zqc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        zqc M = zqc.M(xuc.class);
        M.H = tLObject;
        M.y = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = on6.M0(2131750460, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        wuc wucVar = (wuc) view;
        wucVar.getClass();
        int i = j6c.s6;
        f6c f6cVar = wucVar.f0;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.Rl, f6cVar);
        if (zqcVar.e) {
            u0 = u02;
        }
        wucVar.e0 = true;
        wucVar.U = u0;
        wucVar.V = u02;
        boolean z2 = zqcVar.H == null;
        wucVar.h0 = z2;
        if (z2 && wucVar.g0 == null) {
            wucVar.g0 = bvc.k(wucVar.getContext(), f6cVar);
        }
        wucVar.d(zqcVar.H, zqcVar.m, zqcVar.n, z);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.y == zqcVar2.y && zqcVar.e == zqcVar2.e && TextUtils.equals(zqcVar.n, zqcVar2.n);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new wuc(context, f6cVar);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.y == zqcVar2.y;
    }
}
