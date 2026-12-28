// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4a b;

    public /* synthetic */ y3a(e4a e4aVar, byte b) {
        this.a = b;
        this.b = e4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e4a e4aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = e4aVar.d;
                og4.I(i).A(arrayList);
                og4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    og4.I(i);
                    if (og4.P(((xa7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((xa7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    og4.I(i);
                    if (!og4.P(((xa7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((xa7) arrayList2.get(i3));
                    }
                }
                nm.h3(new d89((Object) e4aVar, arrayList3, (Object) arrayList4, (byte) 20));
                break;
            default:
                e eVar = e4aVar.K;
                eVar.showDialog(new lt8(eVar, 2, false));
                break;
        }
    }
}
