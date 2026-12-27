// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj8 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ a38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zj8(a38 a38Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = a38Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                ((yk8) a38Var).P0((boolean[]) obj4, this.b, this.c, (wj8) obj3, (jdb) obj, (f31) obj2);
                break;
            default:
                geb gebVar = (geb) a38Var;
                g75 g75Var = (g75) obj3;
                ((f31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    pcb pcbVar = gebVar.O2;
                    if (pcbVar != null) {
                        pcbVar.a(this.b, this.c, g75Var != null);
                    }
                    if (g75Var != null) {
                        an.h3(new y65(g75Var, (byte) 3));
                        gebVar.P0 = true;
                    }
                    gebVar.dismiss();
                    break;
                }
                break;
        }
    }
}
