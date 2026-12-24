// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z42 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ ai9 e;

    public /* synthetic */ z42(ai9 ai9Var, ViewGroup viewGroup, fc7 fc7Var, boolean z, byte b) {
        this.a = b;
        this.e = ai9Var;
        this.d = viewGroup;
        this.b = fc7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        ai9 ai9Var = this.e;
        ViewGroup viewGroup = this.d;
        fc7 fc7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                jqa jqaVar = (jqa) viewGroup;
                jqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                a52 a52Var = (a52) ai9Var;
                nk4 nk4Var = a52Var.I;
                b52 b52Var = a52Var.Y;
                if (!b52Var.d.h2.L()) {
                    jqaVar.b(false, z);
                    break;
                } else {
                    int i1 = fc7Var.i1();
                    nk4Var.a = fc7.E0(fc7Var.k);
                    nk4Var.b = i1;
                    jqaVar.b(b52Var.i0.containsKey(nk4Var), z);
                    break;
                }
            case 1:
                ii3 ii3Var = (ii3) viewGroup;
                ii3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var = ((ok4) ai9Var).c;
                if (!vk4Var.p0.m()) {
                    ii3Var.b0(false, z);
                    break;
                } else {
                    nk4 nk4Var2 = vk4Var.T;
                    int i12 = fc7Var.i1();
                    nk4Var2.a = fc7.E0(fc7Var.k);
                    nk4Var2.b = i12;
                    ii3Var.b0(vk4Var.p0.b(vk4Var.T), z);
                    break;
                }
            case 2:
                jqa jqaVar2 = (jqa) viewGroup;
                jqaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var2 = ((qk4) ai9Var).w;
                if (!vk4Var2.p0.m()) {
                    jqaVar2.b(false, z);
                    break;
                } else {
                    nk4 nk4Var3 = vk4Var2.T;
                    int i13 = fc7Var.i1();
                    nk4Var3.a = fc7.E0(fc7Var.k);
                    nk4Var3.b = i13;
                    jqaVar2.b(vk4Var2.p0.b(vk4Var2.T), z);
                    break;
                }
            case 3:
                fqa fqaVar = (fqa) viewGroup;
                fqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var3 = ((qk4) ai9Var).w;
                if (!vk4Var3.p0.m()) {
                    fqaVar.e(false, z);
                    break;
                } else {
                    nk4 nk4Var4 = vk4Var3.T;
                    int i14 = fc7Var.i1();
                    nk4Var4.a = fc7.E0(fc7Var.k);
                    nk4Var4.b = i14;
                    fqaVar.e(vk4Var3.p0.b(vk4Var3.T), z);
                    break;
                }
            default:
                mqa mqaVar = (mqa) viewGroup;
                mqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var4 = ((sk4) ai9Var).w;
                if (!vk4Var4.p0.m()) {
                    mqaVar.f(false, z);
                    break;
                } else {
                    nk4 nk4Var5 = vk4Var4.T;
                    int i15 = fc7Var.i1();
                    nk4Var5.a = fc7.E0(fc7Var.k);
                    nk4Var5.b = i15;
                    mqaVar.f(vk4Var4.p0.b(vk4Var4.T), z);
                    break;
                }
        }
        return true;
    }
}
