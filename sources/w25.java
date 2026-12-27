// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class w25 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w25(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !x25.i0.containsKey(str)) {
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
                return ((ra5) obj2).d;
            case 2:
                lu8 lu8Var = (lu8) obj2;
                return Math.max(1, qu8.a(lu8Var.q) + qu8.a(lu8Var.o) + qu8.a(lu8Var.n) + qu8.a(lu8Var.m) + qu8.a(lu8Var.l) + qu8.a(lu8Var.k) + qu8.a(lu8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
