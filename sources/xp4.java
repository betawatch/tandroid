// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xp4 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xp4(pu2 pu2Var, qu2 qu2Var) {
        this.a = (byte) 3;
        this.b = qu2Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                yp4 yp4Var = (yp4) obj;
                if (yp4Var == null) {
                    yp4Var = new yp4(-3);
                }
                ((t07) this.b).O(yp4Var);
                return;
            case 1:
                yp4 yp4Var2 = (yp4) obj;
                synchronized (zp4.c) {
                    vqa vqaVar = zp4.d;
                    ArrayList arrayList = (ArrayList) vqaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    vqaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((su2) arrayList.get(i)).accept(yp4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((mi0) ((ng0) this.b).b).f((ri0) obj, arrayList2);
                return;
            default:
                ((qu2) this.b).d((ri0) obj);
                return;
        }
    }

    public /* synthetic */ xp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
