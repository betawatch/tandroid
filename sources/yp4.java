// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yp4 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yp4(pu2 pu2Var, qu2 qu2Var) {
        this.a = (byte) 3;
        this.b = qu2Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                zp4 zp4Var = (zp4) obj;
                if (zp4Var == null) {
                    zp4Var = new zp4(-3);
                }
                ((u07) this.b).O(zp4Var);
                return;
            case 1:
                zp4 zp4Var2 = (zp4) obj;
                synchronized (aq4.c) {
                    uqa uqaVar = aq4.d;
                    ArrayList arrayList = (ArrayList) uqaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    uqaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((su2) arrayList.get(i)).accept(zp4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((mi0) ((ng0) this.b).b).b((ri0) obj, arrayList2);
                return;
            default:
                ((qu2) this.b).d((ri0) obj);
                return;
        }
    }

    public /* synthetic */ yp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
