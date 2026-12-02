// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class woa extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ yoa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ woa(yoa yoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = yoaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                woa woaVar = new woa(yoaVar, dy2Var, (byte) 0);
                woaVar.b = obj;
                return woaVar;
            default:
                woa woaVar2 = new woa(yoaVar, dy2Var, (byte) 1);
                woaVar2.b = obj;
                return woaVar2;
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        mea meaVar = (mea) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((woa) create(meaVar, dy2Var)).invokeSuspend(lecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        byte b = this.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                m3f.b(obj);
                mea meaVar = (mea) this.b;
                yoaVar.d.getClass();
                return mea.a(meaVar, null, wwb.a(), null, 5);
            default:
                m3f.b(obj);
                mea meaVar2 = (mea) this.b;
                dt8 dt8Var = yoaVar.f;
                boolean d = yoaVar.d(meaVar2);
                Map map = meaVar2.c;
                if (map != null) {
                    dt8Var.getClass();
                    z = false;
                    if (!dt8Var.f) {
                        ArrayList c = t4.c(dt8Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = c.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = c.get(i);
                            i++;
                            ft8 ft8Var = (ft8) obj2;
                            bt8 bt8Var = (bt8) map.get(ft8Var.a);
                            a28 a28Var = bt8Var != null ? new a28(ft8Var, bt8Var) : null;
                            if (a28Var != null) {
                                arrayList.add(a28Var);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                a28 a28Var2 = (a28) obj3;
                                ft8 ft8Var2 = (ft8) a28Var2.a;
                                bt8 bt8Var2 = (bt8) a28Var2.b;
                                boolean a = uu5.a(dt8Var.a(), ft8Var2.a);
                                int i3 = ft8Var2.b;
                                if (a) {
                                    if (i3 == bt8Var2.a && uu5.a((String) dt8Var.d.getValue(), bt8Var2.b)) {
                                    }
                                } else if (i3 != bt8Var2.a) {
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
                boolean c2 = yoaVar.c(meaVar2);
                if (z) {
                    map = dt8Var.b(g44.a);
                } else if (c2) {
                    map = dt8Var.b(map);
                }
                qea qeaVar = z ? null : meaVar2.a;
                if (!d && !z) {
                    return c2 ? mea.a(meaVar2, null, null, dt8Var.b(map), 3) : meaVar2;
                }
                qea a2 = yoaVar.b.a(qeaVar);
                wea weaVar = yoaVar.c;
                k0e.b(jke.a(weaVar.e), new uea(weaVar, a2, null));
                dt8Var.f = true;
                return new mea(a2, null, map);
        }
    }
}
