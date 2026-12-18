// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vx5 extends jr {
    public final /* synthetic */ byte e;
    public final /* synthetic */ py5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx5(py5 py5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = py5Var;
    }

    @Override // jr
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        py5 py5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = py5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) py5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            cm.A2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = py5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) py5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            cm.A2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) py5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof gn;
                if (z) {
                    py5Var.f.remove((gn) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((gn) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof bi9) {
                        ((bi9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // jr
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof gn) {
                    this.f.f.add((gn) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override // jr
    public final int v(Object obj) {
        switch (this.e) {
        }
        return py5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vx5(py5 py5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = py5Var;
    }
}
