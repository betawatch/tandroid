// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yy9 b;

    public /* synthetic */ vy9(yy9 yy9Var, byte b) {
        this.a = b;
        this.b = yy9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r8.u0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r8.u0 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r8.u0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0049, code lost:
    
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        r8.scrollBy(r0 * r2, 0);
        pm.h3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        yy9 yy9Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                nve nveVar = yy9Var.e;
                yy9Var.f0 = false;
                yy9Var.c0 = yy9Var.getScrollX() + yy9Var.d0;
                tabSize = yy9Var.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                yy9Var.b0 = ceil;
                yy9Var.a0 = ceil;
                if (yy9Var.e(ceil) && ceil >= 0 && ceil < nveVar.getChildCount()) {
                    try {
                        yy9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yy9Var.h0 = 0.0f;
                    yy9Var.w = 0.0f;
                    View childAt = nveVar.getChildAt(ceil);
                    yy9Var.s = childAt;
                    yy9Var.g0 = childAt.getX() - yy9Var.getScrollX();
                    yy9Var.s.invalidate();
                    nveVar.invalidate();
                    yy9Var.j();
                    yy9Var.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - yy9Var.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, pm.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, pm.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, pm.M(1.0f));
                    break;
                }
        }
    }
}
