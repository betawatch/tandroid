// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wo4 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wo4(vt2 vt2Var, wt2 wt2Var) {
        this.a = (byte) 3;
        this.b = wt2Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xo4 xo4Var = (xo4) obj;
                if (xo4Var == null) {
                    xo4Var = new xo4(-3);
                }
                ((uy6) this.b).F(xo4Var);
                return;
            case 1:
                xo4 xo4Var2 = (xo4) obj;
                synchronized (yo4.c) {
                    goa goaVar = yo4.d;
                    ArrayList arrayList = (ArrayList) goaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    goaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((yt2) arrayList.get(i)).accept(xo4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((ci0) ((tg0) this.b).b).b((gi0) obj, arrayList2);
                return;
            default:
                ((wt2) this.b).e((gi0) obj);
                return;
        }
    }

    public /* synthetic */ wo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
