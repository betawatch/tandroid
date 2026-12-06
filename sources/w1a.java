// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z1a b;

    public /* synthetic */ w1a(z1a z1aVar, byte b) {
        this.a = b;
        this.b = z1aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r8.r0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r8.r0 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r8.r0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0049, code lost:
    
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        r8.scrollBy(r0 * r2, 0);
        ul.e3(r8.t0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int tabSize;
        int max;
        byte b = this.a;
        z1a z1aVar = this.b;
        int i = 1;
        switch (b) {
            case 0:
                gwb gwbVar = z1aVar.e;
                z1aVar.c0 = false;
                z1aVar.W = z1aVar.getScrollX() + z1aVar.a0;
                tabSize = z1aVar.getTabSize();
                int ceil = ((int) Math.ceil(r3 / tabSize)) - 1;
                z1aVar.V = ceil;
                z1aVar.U = ceil;
                if (z1aVar.e(ceil) && ceil >= 0 && ceil < gwbVar.getChildCount()) {
                    try {
                        z1aVar.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    z1aVar.e0 = 0.0f;
                    z1aVar.w = 0.0f;
                    View childAt = gwbVar.getChildAt(ceil);
                    z1aVar.s = childAt;
                    z1aVar.d0 = childAt.getX() - z1aVar.getScrollX();
                    z1aVar.s.invalidate();
                    gwbVar.invalidate();
                    z1aVar.j();
                    z1aVar.invalidate();
                    break;
                }
                break;
            default:
                long currentTimeMillis = System.currentTimeMillis() - z1aVar.s0;
                if (currentTimeMillis >= 3000) {
                    if (currentTimeMillis >= 5000) {
                        max = Math.max(1, ul.M(4.0f));
                        break;
                    } else {
                        max = Math.max(1, ul.M(2.0f));
                        break;
                    }
                } else {
                    max = Math.max(1, ul.M(1.0f));
                    break;
                }
        }
    }
}
