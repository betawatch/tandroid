// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gea b;

    public /* synthetic */ zda(gea geaVar, byte b) {
        this.a = b;
        this.b = geaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gea geaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = geaVar.d;
                ok4.I(i).A(arrayList);
                ok4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ok4.I(i);
                    if (ok4.P(((fi7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((fi7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ok4.I(i);
                    if (!ok4.P(((fi7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((fi7) arrayList2.get(i3));
                    }
                }
                cn.g3(new dd9(geaVar, arrayList3, arrayList4, (byte) 21));
                break;
            default:
                e eVar = geaVar.K;
                eVar.showDialog(new z19(eVar, 2, false));
                break;
        }
    }
}
