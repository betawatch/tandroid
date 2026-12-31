// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class y3h {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(e eVar, int i, s8d s8dVar) {
        if (eVar == null || s8dVar == null) {
            return;
        }
        String r = iif.r(s8dVar);
        byte b = 0;
        Object[] objArr = 0;
        if (!s8dVar.bot || !s8dVar.bot_can_edit) {
            j41.b0(eVar).t(pm.X2(rf6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = rf6.M0(2131753006, null);
        String M02 = rf6.M0(2131748816, null);
        xr0 xr0Var = new xr0(i, s8dVar, b);
        i15 i15Var = i15.r2;
        oh2 oh2Var = new oh2((byte) 17, (boolean) (objArr == true ? 1 : 0));
        oh2Var.b = M0;
        oh2Var.c = M02;
        oh2Var.d = xr0Var;
        i15.b1(eVar, false, null, oh2Var);
    }
}
