// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vx4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !wx4.f0.containsKey(str)) {
                    bitmap.recycle();
                    break;
                }
                break;
            default:
                super.entryRemoved(z, obj, obj2, obj3);
                break;
        }
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                return ((z45) obj2).d;
            case 2:
                kn8 kn8Var = (kn8) obj2;
                return Math.max(1, pn8.a(kn8Var.q) + pn8.a(kn8Var.o) + pn8.a(kn8Var.n) + pn8.a(kn8Var.m) + pn8.a(kn8Var.l) + pn8.a(kn8Var.k) + pn8.a(kn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
