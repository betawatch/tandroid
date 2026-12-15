// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu4 implements aw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // aw4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dv4 dv4Var = (dv4) obj2;
                obc obcVar = (obc) obj;
                if (obcVar == null) {
                    return null;
                }
                if ((dv4Var.b & 2048) == 0 || !dn2.e(obcVar.g)) {
                    return obcVar;
                }
                return null;
            case 1:
                io7 io7Var = (io7) obj2;
                obc obcVar2 = (obc) obj;
                if (obcVar2 == null) {
                    return null;
                }
                if ((io7Var.b & 1024) == 0 || !dn2.e(obcVar2.g)) {
                    return obcVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                su5 su5Var = (su5) ((vt4) obj2).c;
                if (!su5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (su5Var.a(height)) {
                    height--;
                }
                if (su5Var.a(width)) {
                    width--;
                }
                return fz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((qd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return fz.r(bitmap2);
        }
    }
}
