// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wya extends krf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ tza e;

    public wya(tza tzaVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = tzaVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // krf
    public final View d(int i) {
        tza tzaVar = this.e;
        if (tzaVar.r0) {
            return tzaVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return tzaVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return tzaVar.n0;
        }
        return this.d;
    }

    @Override // krf
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // krf
    public final int h(int i) {
        return i;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
    }
}
