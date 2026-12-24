// default package

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zhd implements cs3, we {
    public final /* synthetic */ cid a;

    public /* synthetic */ zhd(cid cidVar) {
        this.a = cidVar;
    }

    @Override // cs3
    public final void a(mv6 mv6Var, ArrayList arrayList) {
        cid cidVar = this.a;
        ArrayList arrayList2 = cidVar.s;
        if (cidVar.r) {
            return;
        }
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ds3 ds3Var = (ds3) obj;
            TLObject tLObject = ds3Var.a;
            if ((tLObject instanceof TLRPC.User) && cid.l0((TLRPC.User) tLObject)) {
                arrayList2.add((TLRPC.User) ds3Var.a);
            }
        }
        za zaVar = cidVar.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        cid cidVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            cidVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
