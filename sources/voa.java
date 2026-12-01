// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class voa extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ xoa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ voa(xoa xoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = xoaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                voa voaVar = new voa(xoaVar, dy2Var, (byte) 0);
                voaVar.b = obj;
                return voaVar;
            default:
                voa voaVar2 = new voa(xoaVar, dy2Var, (byte) 1);
                voaVar2.b = obj;
                return voaVar2;
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        lea leaVar = (lea) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((voa) create(leaVar, dy2Var)).invokeSuspend(jecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                l3f.b(obj);
                lea leaVar = (lea) this.b;
                xoaVar.d.getClass();
                return lea.a(leaVar, null, uwb.a(), null, 5);
            default:
                l3f.b(obj);
                lea leaVar2 = (lea) this.b;
                ct8 ct8Var = xoaVar.f;
                boolean d = xoaVar.d(leaVar2);
                Map map = leaVar2.c;
                if (map != null) {
                    ct8Var.getClass();
                    z = false;
                    if (!ct8Var.f) {
                        ArrayList c = t4.c(ct8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            et8 et8Var = (et8) obj2;
                            at8 at8Var = (at8) map.get(et8Var.a);
                            z18 z18Var = at8Var != null ? new z18(et8Var, at8Var) : null;
                            if (z18Var != null) {
                                arrayList.add(z18Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                z18 z18Var2 = (z18) obj3;
                                et8 et8Var2 = (et8) z18Var2.a;
                                at8 at8Var2 = (at8) z18Var2.b;
                                boolean a = vu5.a(ct8Var.a(), et8Var2.a);
                                int i3 = et8Var2.b;
                                if (a) {
                                    if (i3 == at8Var2.a && vu5.a((String) ct8Var.d.getValue(), at8Var2.b)) {
                                    }
                                } else if (i3 != at8Var2.a) {
                                }
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean c2 = xoaVar.c(leaVar2);
                if (z) {
                    map = ct8Var.b(h44.a);
                } else if (c2) {
                    map = ct8Var.b(map);
                }
                pea peaVar = z ? null : leaVar2.a;
                if (!d && !z) {
                    return c2 ? lea.a(leaVar2, null, null, ct8Var.b(map), 3) : leaVar2;
                }
                pea a2 = xoaVar.b.a(peaVar);
                vea veaVar = xoaVar.c;
                j0e.b(ike.a(veaVar.e), new tea(veaVar, a2, null));
                ct8Var.f = true;
                return new lea(a2, null, map);
        }
    }
}
