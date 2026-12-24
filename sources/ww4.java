// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ww4 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ww4(ly2 ly2Var, my2 my2Var) {
        this.a = (byte) 3;
        this.b = my2Var;
    }

    @Override // oy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xw4 xw4Var = (xw4) obj;
                if (xw4Var == null) {
                    xw4Var = new xw4(-3);
                }
                ((ab7) this.b).J(xw4Var);
                return;
            case 1:
                xw4 xw4Var2 = (xw4) obj;
                synchronized (yw4.c) {
                    f5b f5bVar = yw4.d;
                    ArrayList arrayList = (ArrayList) f5bVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    f5bVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((oy2) arrayList.get(i)).accept(xw4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((xk0) ((wg0) this.b).b).b((bl0) obj, arrayList2);
                return;
            default:
                ((my2) this.b).d((bl0) obj);
                return;
        }
    }

    public /* synthetic */ ww4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
