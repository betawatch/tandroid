// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gda b;

    public /* synthetic */ zca(gda gdaVar, byte b) {
        this.a = b;
        this.b = gdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gda gdaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = gdaVar.d;
                mk4.I(i).A(arrayList);
                mk4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mk4.I(i);
                    if (mk4.P(((qh7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((qh7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    mk4.I(i);
                    if (!mk4.P(((qh7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((qh7) arrayList2.get(i3));
                    }
                }
                cn.g3(new ig9((Object) gdaVar, arrayList3, (Object) arrayList4, (byte) 20));
                break;
            default:
                e eVar = gdaVar.K;
                eVar.showDialog(new a19(eVar, 2, false));
                break;
        }
    }
}
