// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zfc extends z4a {
    public final /* synthetic */ kgc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zfc(kgc kgcVar, Context context, yxb yxbVar) {
        super(context, 14.0f, yxbVar);
        this.f = kgcVar;
    }

    @Override // z4a
    public final void a(String str) {
        xeb xebVar = this.f.w;
        web webVar = xebVar.T;
        int i = xebVar.c;
        if (xebVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(xebVar.O, true);
            xebVar.O = 0;
        }
        if (xebVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(xebVar.P, true);
            xebVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            xebVar.S = null;
            xebVar.G.clear();
            xebVar.J.clear();
            xebVar.F.clear();
            xebVar.e.b(false);
            xebVar.f();
        } else {
            xebVar.S = str.toLowerCase();
        }
        bm.r(webVar);
        bm.g3(webVar, 300L);
    }
}
