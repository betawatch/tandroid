// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xu4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !yu4.f0.containsKey(str)) {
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
                return ((b15) obj2).d;
            case 2:
                bh8 bh8Var = (bh8) obj2;
                return Math.max(1, gh8.a(bh8Var.q) + gh8.a(bh8Var.o) + gh8.a(bh8Var.n) + gh8.a(bh8Var.m) + gh8.a(bh8Var.l) + gh8.a(bh8Var.k) + gh8.a(bh8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
