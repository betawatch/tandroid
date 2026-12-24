// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wr4 implements dw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr4(aw2 aw2Var, bw2 bw2Var) {
        this.a = (byte) 3;
        this.b = bw2Var;
    }

    @Override // dw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xr4 xr4Var = (xr4) obj;
                if (xr4Var == null) {
                    xr4Var = new xr4(-3);
                }
                ((vj2) this.b).U(xr4Var);
                return;
            case 1:
                xr4 xr4Var2 = (xr4) obj;
                synchronized (yr4.c) {
                    nxa nxaVar = yr4.d;
                    ArrayList arrayList = (ArrayList) nxaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    nxaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((dw2) arrayList.get(i)).accept(xr4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((lj0) ((mh0) this.b).b).b((pj0) obj, arrayList2);
                return;
            default:
                ((bw2) this.b).d((pj0) obj);
                return;
        }
    }

    public /* synthetic */ wr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
