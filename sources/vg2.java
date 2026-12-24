// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vg2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((yg2) obj4).a();
                el.D((Context) obj3, (h8c) obj2, new ri(this.b, (xg2) obj, (byte) 4));
                break;
            case 1:
                ut3 ut3Var = (ut3) obj4;
                String str = (String) obj3;
                ns3 ns3Var = (ns3) obj2;
                z65 z65Var = (z65) obj;
                ut3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(ns3Var.a());
                }
                ArrayList o = hqc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    zpc zpcVar = (zpc) obj5;
                    if (zpcVar != null && hashSet.add(zpcVar.a)) {
                        arrayList3.add(zpcVar.a);
                        arrayList4.add(zpcVar.b);
                    }
                }
                ArrayList n = hqc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    zpc zpcVar2 = (zpc) obj6;
                    if (zpcVar2 != null && hashSet.add(zpcVar2.a)) {
                        arrayList3.add(zpcVar2.a);
                        arrayList4.add(zpcVar2.b);
                    }
                }
                ns3 ns3Var2 = ut3Var.N;
                boolean z = (ns3Var2 == null || ns3Var2.e == null || ut3Var.M == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(ut3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(ut3Var.N.e)));
                    arrayList2.add(new pt3(ut3Var, str2, (byte) 1));
                }
                z65Var.h(arrayList, arrayList2);
                break;
            default:
                fl2 fl2Var = (fl2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((i01) obj4).dismiss();
                Activity X = cn.X((Activity) obj3);
                if (X != null) {
                    pq7.f1().edit().putBoolean("callmiconstart", fl2Var.a.q).apply();
                    d8d.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
