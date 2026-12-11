// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zdc extends r3a {
    public final /* synthetic */ kec f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zdc(kec kecVar, Context context, ewb ewbVar) {
        super(context, 14.0f, ewbVar);
        this.f = kecVar;
    }

    @Override // r3a
    public final void a(String str) {
        hdb hdbVar = this.f.w;
        gdb gdbVar = hdbVar.T;
        int i = hdbVar.c;
        if (hdbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(hdbVar.O, true);
            hdbVar.O = 0;
        }
        if (hdbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(hdbVar.P, true);
            hdbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            hdbVar.S = null;
            hdbVar.G.clear();
            hdbVar.J.clear();
            hdbVar.F.clear();
            hdbVar.e.b(false);
            hdbVar.f();
        } else {
            hdbVar.S = str.toLowerCase();
        }
        am.r(gdbVar);
        am.g3(gdbVar, 300L);
    }
}
