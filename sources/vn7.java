// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vn7 implements xfe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ m28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vn7(wp7 wp7Var, long j, e eVar, l3d l3dVar, boolean z) {
        this.d = wp7Var;
        this.c = j;
        this.e = eVar;
        this.f = l3dVar;
        this.b = z;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) m28Var;
                e eVar = (e) obj4;
                l3d l3dVar = (l3d) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    dl.c0(wp7Var.currentAccount, tL_error, eVar, l3dVar, Boolean.valueOf(z));
                    break;
                } else {
                    wp7Var.getClass();
                    an.i3(new mk7(wp7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                nze nzeVar = (nze) m28Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(nzeVar.f, nzeVar.h, nzeVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = nzeVar.getConnectionsManager().getCurrentTime();
                    an.x1(nzeVar.L);
                    bwe.V0(nzeVar.getParentActivity(), nzeVar.getCurrentAccount(), wallettransaction, new eze(nzeVar, cVar, this.c, (byte) 1), new cze(nzeVar, (byte) 4), nzeVar.v0(), null, nzeVar.getResourceProvider());
                    an.i3(new aze(nzeVar, (byte) 3), 1000L);
                    break;
                } else {
                    nzeVar.h0.setLoading(false);
                    w51.b0(nzeVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ vn7(nze nzeVar, String str, boolean z, c cVar, long j) {
        this.d = nzeVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
