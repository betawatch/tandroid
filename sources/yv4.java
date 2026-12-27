// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv4 implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ow1 b;
    public final /* synthetic */ ww5 c;

    public /* synthetic */ yv4(ow1 ow1Var, ww5 ww5Var) {
        this.b = ow1Var;
        this.c = ww5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        ww5 ww5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = ww5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof yp3) && !(eVar instanceof jw6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof jw6) ? ((jw6) eVar2).Q : eVar2;
                    z = eVar3 instanceof yp3;
                    ow1 ow1Var = this.b;
                    if (z) {
                        ow1Var.a(eVar2);
                        break;
                    } else {
                        yp3 yp3Var = (yp3) eVar3;
                        yp3Var.n3();
                        an.i3(new wq1(yp3Var, num, ow1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof jw6)) {
                }
                z = eVar3 instanceof yp3;
                ow1 ow1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(ww5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ yv4(ww5 ww5Var, ow1 ow1Var) {
        this.c = ww5Var;
        this.b = ow1Var;
    }
}
