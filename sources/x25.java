// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x25 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x25(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !y25.i0.containsKey(str)) {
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
                return ((sa5) obj2).d;
            case 2:
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                lv8 lv8Var = (lv8) obj2;
                return Math.max(1, qv8.a(lv8Var.q) + qv8.a(lv8Var.o) + qv8.a(lv8Var.n) + qv8.a(lv8Var.m) + qv8.a(lv8Var.l) + qv8.a(lv8Var.k) + qv8.a(lv8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
