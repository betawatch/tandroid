// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class yx4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !zx4.f0.containsKey(str)) {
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
                return ((c55) obj2).d;
            case 2:
                nn8 nn8Var = (nn8) obj2;
                return Math.max(1, sn8.a(nn8Var.q) + sn8.a(nn8Var.o) + sn8.a(nn8Var.n) + sn8.a(nn8Var.m) + sn8.a(nn8Var.l) + sn8.a(nn8Var.k) + sn8.a(nn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
