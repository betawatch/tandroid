// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bca b;

    public /* synthetic */ yba(bca bcaVar, byte b) {
        this.a = b;
        this.b = bcaVar;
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
        cn.g3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        bca bcaVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                r7c r7cVar = bcaVar.e;
                bcaVar.f0 = false;
                bcaVar.c0 = bcaVar.getScrollX() + bcaVar.d0;
                tabSize = bcaVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                bcaVar.b0 = ceil;
                bcaVar.a0 = ceil;
                if (bcaVar.e(ceil) && ceil >= 0 && ceil < r7cVar.getChildCount()) {
                    try {
                        bcaVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    bcaVar.h0 = 0.0f;
                    bcaVar.w = 0.0f;
                    View childAt = r7cVar.getChildAt(ceil);
                    bcaVar.s = childAt;
                    bcaVar.g0 = childAt.getX() - bcaVar.getScrollX();
                    bcaVar.s.invalidate();
                    r7cVar.invalidate();
                    bcaVar.j();
                    bcaVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - bcaVar.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, cn.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, cn.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, cn.M(1.0f));
                    break;
                }
        }
    }
}
