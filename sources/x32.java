// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x32 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y57 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ k99 e;

    public /* synthetic */ x32(k99 k99Var, ViewGroup viewGroup, y57 y57Var, boolean z, byte b) {
        this.a = b;
        this.e = k99Var;
        this.d = viewGroup;
        this.b = y57Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        k99 k99Var = this.e;
        ViewGroup viewGroup = this.d;
        y57 y57Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                mha mhaVar = (mha) viewGroup;
                mhaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                y32 y32Var = (y32) k99Var;
                nh4 nh4Var = y32Var.I;
                z32 z32Var = y32Var.Y;
                if (!z32Var.b.U2.z()) {
                    mhaVar.b(false, z);
                    break;
                } else {
                    int e1 = y57Var.e1();
                    nh4Var.a = y57.B0(y57Var.k);
                    nh4Var.b = e1;
                    mhaVar.b(z32Var.U.containsKey(nh4Var), z);
                    break;
                }
            case 1:
                xf3 xf3Var = (xf3) viewGroup;
                xf3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var = ((oh4) k99Var).c;
                if (!vh4Var.p0.u()) {
                    xf3Var.d0(false, z);
                    break;
                } else {
                    nh4 nh4Var2 = vh4Var.T;
                    int e12 = y57Var.e1();
                    nh4Var2.a = y57.B0(y57Var.k);
                    nh4Var2.b = e12;
                    xf3Var.d0(vh4Var.p0.d(vh4Var.T), z);
                    break;
                }
            case 2:
                mha mhaVar2 = (mha) viewGroup;
                mhaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var2 = ((qh4) k99Var).w;
                if (!vh4Var2.p0.u()) {
                    mhaVar2.b(false, z);
                    break;
                } else {
                    nh4 nh4Var3 = vh4Var2.T;
                    int e13 = y57Var.e1();
                    nh4Var3.a = y57.B0(y57Var.k);
                    nh4Var3.b = e13;
                    mhaVar2.b(vh4Var2.p0.d(vh4Var2.T), z);
                    break;
                }
            case 3:
                iha ihaVar = (iha) viewGroup;
                ihaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var3 = ((qh4) k99Var).w;
                if (!vh4Var3.p0.u()) {
                    ihaVar.e(false, z);
                    break;
                } else {
                    nh4 nh4Var4 = vh4Var3.T;
                    int e14 = y57Var.e1();
                    nh4Var4.a = y57.B0(y57Var.k);
                    nh4Var4.b = e14;
                    ihaVar.e(vh4Var3.p0.d(vh4Var3.T), z);
                    break;
                }
            default:
                pha phaVar = (pha) viewGroup;
                phaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var4 = ((sh4) k99Var).w;
                if (!vh4Var4.p0.u()) {
                    phaVar.f(false, z);
                    break;
                } else {
                    nh4 nh4Var5 = vh4Var4.T;
                    int e15 = y57Var.e1();
                    nh4Var5.a = y57.B0(y57Var.k);
                    nh4Var5.b = e15;
                    phaVar.f(vh4Var4.p0.d(vh4Var4.T), z);
                    break;
                }
        }
        return true;
    }
}
