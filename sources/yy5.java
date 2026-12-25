// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yy5 extends js {
    public final /* synthetic */ byte e;
    public final /* synthetic */ sz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy5(sz5 sz5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = sz5Var;
    }

    @Override // js
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        sz5 sz5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = sz5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) sz5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            cn.B2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = sz5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) sz5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            cn.B2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) sz5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof ho;
                if (z) {
                    sz5Var.f.remove((ho) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((ho) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof vi9) {
                        ((vi9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // js
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof ho) {
                    this.f.f.add((ho) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override // js
    public final int v(Object obj) {
        switch (this.e) {
        }
        return sz5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yy5(sz5 sz5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = sz5Var;
    }
}
