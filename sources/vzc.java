// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vzc implements vm3, ed {
    public final /* synthetic */ xzc a;

    public /* synthetic */ vzc(xzc xzcVar) {
        this.a = xzcVar;
    }

    @Override // vm3
    public final void a(fl6 fl6Var, ArrayList arrayList) {
        xzc xzcVar = this.a;
        ArrayList arrayList2 = xzcVar.s;
        if (xzcVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wm3 wm3Var = (wm3) obj;
            TLObject tLObject = wm3Var.a;
            if ((tLObject instanceof TLRPC.User) && xzc.e0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) wm3Var.a);
            }
        }
        va vaVar = xzcVar.a;
        if (vaVar != null) {
            vaVar.g3.O(true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        xzc xzcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            xzcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
