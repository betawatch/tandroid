// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3a b;

    public /* synthetic */ y2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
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
        nm.h3(r8.w0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        b3a b3aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                oje ojeVar = b3aVar.e;
                b3aVar.f0 = false;
                b3aVar.c0 = b3aVar.getScrollX() + b3aVar.d0;
                tabSize = b3aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                b3aVar.b0 = ceil;
                b3aVar.a0 = ceil;
                if (b3aVar.e(ceil) && ceil >= 0 && ceil < ojeVar.getChildCount()) {
                    try {
                        b3aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    b3aVar.h0 = 0.0f;
                    b3aVar.w = 0.0f;
                    View childAt = ojeVar.getChildAt(ceil);
                    b3aVar.s = childAt;
                    b3aVar.g0 = childAt.getX() - b3aVar.getScrollX();
                    b3aVar.s.invalidate();
                    ojeVar.invalidate();
                    b3aVar.j();
                    b3aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - b3aVar.v0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, nm.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, nm.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, nm.M(1.0f));
                    break;
                }
        }
    }
}
