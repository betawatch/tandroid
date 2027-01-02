// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ycf extends tv9 {
    public final /* synthetic */ ddf f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycf(ddf ddfVar, Context context, ave aveVar) {
        super(context, 14.0f, aveVar);
        this.f = ddfVar;
    }

    @Override // tv9
    public final void a(String str) {
        k2b k2bVar = this.f.w;
        wq9 wq9Var = k2bVar.W;
        int i = k2bVar.c;
        if (k2bVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(k2bVar.R, true);
            k2bVar.R = 0;
        }
        if (k2bVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(k2bVar.S, true);
            k2bVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            k2bVar.V = null;
            k2bVar.J.clear();
            k2bVar.M.clear();
            k2bVar.I.clear();
            k2bVar.e.S(false);
            k2bVar.f();
        } else {
            k2bVar.V = str.toLowerCase();
        }
        pm.r(wq9Var);
        pm.i3(wq9Var, 300L);
    }
}
