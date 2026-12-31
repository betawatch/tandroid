// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zp5 extends wr {
    public final /* synthetic */ byte e;
    public final /* synthetic */ sq5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp5(sq5 sq5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = sq5Var;
    }

    @Override // wr
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        sq5 sq5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = sq5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) sq5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            pm.B2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = sq5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) sq5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            pm.B2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) sq5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof tn;
                if (z) {
                    sq5Var.f.remove((tn) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((tn) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof a79) {
                        ((a79) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // wr
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof tn) {
                    this.f.f.add((tn) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override // wr
    public final int v(Object obj) {
        switch (this.e) {
        }
        return sq5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zp5(sq5 sq5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = sq5Var;
    }
}
