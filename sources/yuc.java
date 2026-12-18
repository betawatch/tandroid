// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yuc {
    public final Context a;
    public final int b;
    public final jz0 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final f6c f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i;
    public final long j;
    public final TLRPC.User k;
    public Runnable l;
    public d51 m;

    public yuc(Context context, int i, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, ArrayList arrayList, f6c f6cVar) {
        TLRPC.Chat M0;
        this.a = context;
        this.b = i;
        this.c = jz0Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.i = arrayList;
        this.f = f6cVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        this.j = peer == null ? 0L : gl3.n(peer);
        ep7 s1 = ep7.s1(i);
        ArrayList arrayList2 = s1.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (gl3.y(dialog.id) && (M0 = s1.M0(Long.valueOf(-dialog.id))) != null && dg2.T(M0) && !dg2.r0(M0) && dg2.t0(M0) && (M0.creator || M0.admin_rights != null)) {
                (dg2.V(M0) ? this.g : this.h).add(M0);
            }
        }
        long j = this.j;
        if (j < 0) {
            TLRPC.Chat M02 = s1.M0(Long.valueOf(-j));
            if (M02 == null || this.g.contains(M02) || this.h.contains(M02)) {
                return;
            }
            (dg2.V(M02) ? this.g : this.h).add(0, M02);
            return;
        }
        if (j <= 0 || j == ztc.h(i).e()) {
            return;
        }
        TLRPC.User X1 = s1.X1(Long.valueOf(this.j));
        if (X1 == null || !X1.bot) {
            this.k = X1;
        } else {
            if (arrayList.contains(X1)) {
                return;
            }
            arrayList.add(0, X1);
        }
    }
}
