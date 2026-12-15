// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ys5 extends ir {
    public final /* synthetic */ byte e;
    public final /* synthetic */ st5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(st5 st5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = st5Var;
    }

    @Override // ir
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        st5 st5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = st5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) st5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            bm.A2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = st5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) st5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            bm.A2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) st5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof fn;
                if (z) {
                    st5Var.f.remove((fn) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((fn) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof eb9) {
                        ((eb9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ir
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof fn) {
                    this.f.f.add((fn) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // ir
    public final int t(Object obj) {
        switch (this.e) {
        }
        return st5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys5(st5 st5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = st5Var;
    }
}
