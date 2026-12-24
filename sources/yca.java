// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bda b;

    public /* synthetic */ yca(bda bdaVar, byte b) {
        this.a = b;
        this.b = bdaVar;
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
        bda bdaVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                z8c z8cVar = bdaVar.e;
                bdaVar.f0 = false;
                bdaVar.c0 = bdaVar.getScrollX() + bdaVar.d0;
                tabSize = bdaVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                bdaVar.b0 = ceil;
                bdaVar.a0 = ceil;
                if (bdaVar.e(ceil) && ceil >= 0 && ceil < z8cVar.getChildCount()) {
                    try {
                        bdaVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    bdaVar.h0 = 0.0f;
                    bdaVar.w = 0.0f;
                    View childAt = z8cVar.getChildAt(ceil);
                    bdaVar.s = childAt;
                    bdaVar.g0 = childAt.getX() - bdaVar.getScrollX();
                    bdaVar.s.invalidate();
                    z8cVar.invalidate();
                    bdaVar.j();
                    bdaVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - bdaVar.v0;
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
