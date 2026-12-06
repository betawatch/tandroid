// default package

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe0 implements af0 {
    public final /* synthetic */ bf0 a;
    public final /* synthetic */ d1e[] b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ uv5[] d;

    public /* synthetic */ xe0(bf0 bf0Var, d1e[] d1eVarArr, Runnable[] runnableArr, uv5[] uv5VarArr) {
        this.a = bf0Var;
        this.b = d1eVarArr;
        this.c = runnableArr;
        this.d = uv5VarArr;
    }

    @Override // af0
    public final void dispose() {
        bf0 bf0Var = this.a;
        d1e[] d1eVarArr = this.b;
        Runnable[] runnableArr = this.c;
        uv5[] uv5VarArr = this.d;
        d1eVarArr[0] = null;
        if (bf0Var.e.contains(runnableArr)) {
            ar3 ar3Var = Utilities.e;
            ar3Var.getClass();
            for (Runnable runnable : runnableArr) {
                ar3Var.a(runnable);
            }
            bf0Var.e.remove(runnableArr);
        }
        for (uv5 uv5Var : uv5VarArr) {
            Bitmap bitmap = (Bitmap) bf0Var.b.remove(uv5Var);
            bf0Var.c.remove(uv5Var);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
