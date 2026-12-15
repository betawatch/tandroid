// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wr4 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr4(cw2 cw2Var, dw2 dw2Var) {
        this.a = (byte) 3;
        this.b = dw2Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xr4 xr4Var = (xr4) obj;
                if (xr4Var == null) {
                    xr4Var = new xr4(-3);
                }
                ((v37) this.b).M(xr4Var);
                return;
            case 1:
                xr4 xr4Var2 = (xr4) obj;
                synchronized (yr4.c) {
                    mva mvaVar = yr4.d;
                    ArrayList arrayList = (ArrayList) mvaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    mvaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((fw2) arrayList.get(i)).accept(xr4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((lj0) ((mh0) this.b).b).b((qj0) obj, arrayList2);
                return;
            default:
                ((dw2) this.b).d((qj0) obj);
                return;
        }
    }

    public /* synthetic */ wr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
