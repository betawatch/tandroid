// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xy4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xy4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !yy4.i0.containsKey(str)) {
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
                return ((q65) obj2).d;
            case 2:
                bn8 bn8Var = (bn8) obj2;
                return Math.max(1, gn8.a(bn8Var.q) + gn8.a(bn8Var.o) + gn8.a(bn8Var.n) + gn8.a(bn8Var.m) + gn8.a(bn8Var.l) + gn8.a(bn8Var.k) + gn8.a(bn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
