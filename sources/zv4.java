// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv4 implements qhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pw1 b;
    public final /* synthetic */ yw5 c;

    public /* synthetic */ zv4(pw1 pw1Var, yw5 yw5Var) {
        this.b = pw1Var;
        this.c = yw5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        yw5 yw5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = yw5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof zp3) && !(eVar instanceof lw6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof lw6) ? ((lw6) eVar2).Q : eVar2;
                    z = eVar3 instanceof zp3;
                    pw1 pw1Var = this.b;
                    if (z) {
                        pw1Var.a(eVar2);
                        break;
                    } else {
                        zp3 zp3Var = (zp3) eVar3;
                        zp3Var.n3();
                        an.i3(new xq1(zp3Var, num, pw1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof lw6)) {
                }
                z = eVar3 instanceof zp3;
                pw1 pw1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(yw5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ zv4(yw5 yw5Var, pw1 pw1Var) {
        this.c = yw5Var;
        this.b = pw1Var;
    }
}
