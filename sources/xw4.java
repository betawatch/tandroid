// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xw4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xw4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !yw4.f0.containsKey(str)) {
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
                return ((b35) obj2).d;
            case 2:
                dl8 dl8Var = (dl8) obj2;
                return Math.max(1, il8.a(dl8Var.q) + il8.a(dl8Var.o) + il8.a(dl8Var.n) + il8.a(dl8Var.m) + il8.a(dl8Var.l) + il8.a(dl8Var.k) + il8.a(dl8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
