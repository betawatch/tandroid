// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                return ((a15) obj2).d;
            case 2:
                ai8 ai8Var = (ai8) obj2;
                return Math.max(1, fi8.a(ai8Var.q) + fi8.a(ai8Var.o) + fi8.a(ai8Var.n) + fi8.a(ai8Var.m) + fi8.a(ai8Var.l) + fi8.a(ai8Var.k) + fi8.a(ai8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
