// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z4f {
    public final boolean a;
    public boolean d;
    public boolean e;
    public final /* synthetic */ a5f g;
    public final ArrayList b = new ArrayList();
    public String c = "";
    public int f = -1;

    public z4f(a5f a5fVar, boolean z) {
        this.g = a5fVar;
        this.a = z;
    }

    public final void a() {
        String str;
        String str2;
        if (this.d || this.e) {
            return;
        }
        this.d = true;
        a5f a5fVar = this.g;
        dl9 dl9Var = a5fVar.S1;
        String str3 = this.c;
        dl9Var.getClass();
        r6e r6eVar = new r6e();
        r6eVar.gift_ids = new ArrayList<>();
        r6eVar.attributes = new ArrayList<>();
        r6eVar.offerable = this.a;
        r6eVar.offset = str3;
        r6eVar.limit = 30;
        ArrayList<Long> arrayList = r6eVar.gift_ids;
        ArrayList arrayList2 = dl9Var.b;
        arrayList.addAll(arrayList2);
        boolean m = dl9Var.m();
        dl9Var.l(r6eVar.attributes, !m);
        if (!TextUtils.isEmpty(dl9Var.c)) {
            boolean startsWith = dl9Var.c.startsWith("#");
            String str4 = dl9Var.c;
            String replace = startsWith ? str4.substring(1).replace(",", "") : str4.replace(",", "");
            if (replace.matches("\\d{1,9}")) {
                r6eVar.gift_num = Integer.parseInt(replace);
            } else {
                String lowerCase = dl9Var.c.toLowerCase();
                int i = 0;
                if (!m && dl9Var.l.isEmpty()) {
                    ArrayList arrayList3 = dl9Var.h;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        tpc tpcVar = (tpc) obj;
                        if (tpcVar.document != null && (str2 = tpcVar.name) != null && str2.toLowerCase().contains(lowerCase)) {
                            jpc jpcVar = new jpc();
                            jpcVar.document_id = tpcVar.document.id;
                            r6eVar.attributes.add(jpcVar);
                        }
                    }
                }
                if (dl9Var.m.isEmpty()) {
                    ArrayList arrayList4 = dl9Var.i;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList4.get(i3);
                        i3++;
                        rpc rpcVar = (rpc) obj2;
                        String str5 = rpcVar.name;
                        if (str5 != null && str5.toLowerCase().contains(lowerCase)) {
                            ipc ipcVar = new ipc();
                            ipcVar.backdrop_id = rpcVar.backdrop_id;
                            r6eVar.attributes.add(ipcVar);
                        }
                    }
                }
                if (dl9Var.n.isEmpty()) {
                    ArrayList arrayList5 = dl9Var.j;
                    int size3 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList5.get(i4);
                        i4++;
                        xpc xpcVar = (xpc) obj3;
                        if (xpcVar.document != null && (str = xpcVar.name) != null && str.toLowerCase().contains(lowerCase)) {
                            kpc kpcVar = new kpc();
                            kpcVar.document_id = xpcVar.document.id;
                            r6eVar.attributes.add(kpcVar);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList6 = o5b.v(dl9Var.a, false).H;
                    int size4 = arrayList6.size();
                    while (i < size4) {
                        Object obj4 = arrayList6.get(i);
                        i++;
                        TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                        String str6 = starGift.title;
                        if (str6 != null && str6.toLowerCase().contains(lowerCase)) {
                            r6eVar.gift_ids.add(Long.valueOf(starGift.id));
                        }
                    }
                }
            }
        }
        this.f = ConnectionsManager.getInstance(a5fVar.a).sendRequest(r6eVar, new kpa(this, (byte) 18));
    }
}
