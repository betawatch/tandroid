// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yca implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gda b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ yca(gda gdaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = gdaVar;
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
        gda gdaVar = this.b;
        switch (b) {
            case 0:
                int i = gdaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = mk4.D(((qh7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        qh7 qh7Var = new qh7(i, ((qh7) arrayList2.get(i2)).k, false, false);
                        qh7Var.z0 = ((qh7) arrayList2.get(i2)).z0;
                        qh7Var.Y5(gdaVar.O, true);
                        arrayList3.add(qh7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = mk4.D(((qh7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        qh7 qh7Var2 = new qh7(i, ((qh7) arrayList.get(i3)).k, false, false);
                        qh7Var2.z0 = ((qh7) arrayList.get(i3)).z0;
                        qh7Var2.Y5(gdaVar.O, true);
                        arrayList4.add(qh7Var2);
                    }
                }
                cn.g3(new yca(gdaVar, str, arrayList3, arrayList4));
                break;
            default:
                plb plbVar = gdaVar.a;
                if (str.equals(gdaVar.P)) {
                    if (gdaVar.r == 0) {
                        gdaVar.R.b(0);
                    }
                    gdaVar.e(arrayList2, arrayList, true);
                    if (gdaVar.r == 0) {
                        plbVar.e(false, true);
                        tj6 tj6Var = plbVar.e;
                        plbVar.d.setText(uo6.M0(2131745362, null));
                        tj6Var.setVisibility(0);
                        tj6Var.setText(uo6.M0(2131745369, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yca(gda gdaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = gdaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
