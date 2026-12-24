// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yqc extends iea {
    public final /* synthetic */ jrc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqc(jrc jrcVar, Context context, h8c h8cVar) {
        super(context, 14.0f, h8cVar);
        this.f = jrcVar;
    }

    @Override // iea
    public final void a(String str) {
        pob pobVar = this.f.w;
        oob oobVar = pobVar.W;
        int i = pobVar.c;
        if (pobVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pobVar.R, true);
            pobVar.R = 0;
        }
        if (pobVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pobVar.S, true);
            pobVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            pobVar.V = null;
            pobVar.J.clear();
            pobVar.M.clear();
            pobVar.I.clear();
            pobVar.e.b(false);
            pobVar.f();
        } else {
            pobVar.V = str.toLowerCase();
        }
        cn.r(oobVar);
        cn.h3(oobVar, 300L);
    }
}
