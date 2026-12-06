// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xq5 extends ar {
    public final /* synthetic */ byte e;
    public final /* synthetic */ rr5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq5(rr5 rr5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = rr5Var;
    }

    @Override // ar
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        rr5 rr5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = rr5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) rr5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            ul.z2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = rr5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) rr5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            ul.z2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) rr5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof ym;
                if (z) {
                    rr5Var.f.remove((ym) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((ym) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof d99) {
                        ((d99) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ar
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof ym) {
                    this.f.f.add((ym) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // ar
    public final int t(Object obj) {
        switch (this.e) {
        }
        return rr5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xq5(rr5 rr5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = rr5Var;
    }
}
