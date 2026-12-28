// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x3a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e4a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ x3a(e4a e4aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = e4aVar;
        this.c = str;
        this.d = arrayList;
        this.e = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.d;
        String str = this.c;
        e4a e4aVar = this.b;
        switch (b) {
            case 0:
                int i = e4aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = og4.D(((xa7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        xa7 xa7Var = new xa7(i, ((xa7) arrayList2.get(i2)).k, false, false);
                        xa7Var.z0 = ((xa7) arrayList2.get(i2)).z0;
                        xa7Var.Z5(e4aVar.O, true);
                        arrayList3.add(xa7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = og4.D(((xa7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        xa7 xa7Var2 = new xa7(i, ((xa7) arrayList.get(i3)).k, false, false);
                        xa7Var2.z0 = ((xa7) arrayList.get(i3)).z0;
                        xa7Var2.Z5(e4aVar.O, true);
                        arrayList4.add(xa7Var2);
                    }
                }
                nm.h3(new x3a(e4aVar, str, arrayList3, arrayList4));
                break;
            default:
                zab zabVar = e4aVar.a;
                if (str.equals(e4aVar.P)) {
                    if (e4aVar.r == 0) {
                        e4aVar.R.b(0);
                    }
                    e4aVar.e(arrayList2, arrayList, true);
                    if (e4aVar.r == 0) {
                        zabVar.e(false, true);
                        kd6 kd6Var = zabVar.e;
                        zabVar.d.setText(ki6.M0(2131745362, null));
                        kd6Var.setVisibility(0);
                        kd6Var.setText(ki6.M0(2131745369, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ x3a(e4a e4aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = e4aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
