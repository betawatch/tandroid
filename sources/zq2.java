// default package

import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zq2(uv7 uv7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = uv7Var;
        this.c = z;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        boolean z = this.c;
        long j = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                br2 br2Var = (br2) obj;
                br2Var.i = null;
                br2Var.g.l(j);
                for (int size = br2Var.j.size() - 1; size >= 0; size--) {
                    if (fj3.n(((nxb) br2Var.j.get(size)).peer) == j) {
                        br2Var.j.remove(size);
                    }
                }
                br2Var.a();
                ar2 ar2Var = br2Var.h;
                if (ar2Var != null) {
                    ar2Var.O();
                }
                gj7 w1 = gj7.w1(br2Var.d);
                long j2 = br2Var.e;
                yq2 yq2Var = new yq2(br2Var, b2);
                xsd xsdVar = new xsd();
                xsdVar.community = w1.j1(j2);
                xsdVar.peer = w1.n1(j);
                xsdVar.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(xsdVar, new lc(b3), new a15((Object) w1, j2, (Object) yq2Var, (byte) 3));
                break;
            case 1:
                ((xp7) ((mk4) obj).a).d.h(j, z);
                break;
            case 2:
                HashSet hashSet = ((xx7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    break;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    break;
                }
            case 3:
                ((jua) ((ti2) obj).c).d.h(j, z);
                break;
            case 4:
                j8b j8bVar = (j8b) obj;
                j8bVar.y1 = j;
                j8bVar.x1 = j;
                if (z) {
                    ig6 ig6Var = j8bVar.z1;
                    ig6Var.c = j;
                    j8bVar.A1.set(ig6Var);
                }
                j8bVar.D0();
                j8bVar.C1.a(true, true);
                i8b i8bVar = j8bVar.w1;
                if (i8bVar != null) {
                    i8bVar.setMyPrivacy(j8bVar.x1);
                    break;
                }
                break;
            case 5:
                xhb xhbVar = (xhb) obj;
                cib cibVar = xhbVar.d0;
                if (z) {
                    int i = cib.W1;
                    gj7.w1(cibVar.a).g3(Long.valueOf(j), new v24(xhbVar, j, b2), yv7.d3);
                    break;
                } else {
                    int i2 = cib.W1;
                    gj7.w1(cibVar.a).j3(0, j, true);
                    break;
                }
            default:
                tte tteVar = (tte) obj;
                tteVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                tteVar.a.l(j);
                tteVar.b.l(j);
                tteVar.d.delete(j);
                tteVar.b(j);
                tub O0 = tteVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    tteVar.o(0, j, z);
                }
                tteVar.z(j, true);
                break;
        }
    }

    public /* synthetic */ zq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
