// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yy4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yy4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !zy4.i0.containsKey(str)) {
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
                return ((r65) obj2).d;
            case 2:
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                to8 to8Var = (to8) obj2;
                return Math.max(1, yo8.a(to8Var.q) + yo8.a(to8Var.o) + yo8.a(to8Var.n) + yo8.a(to8Var.m) + yo8.a(to8Var.l) + yo8.a(to8Var.k) + yo8.a(to8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
