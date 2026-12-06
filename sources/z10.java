// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z10 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l30 b;

    public /* synthetic */ z10(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                l30Var.N1 = !((Boolean) obj2).booleanValue();
                MediaController z = MediaController.z();
                x7 x7Var = l30Var.M1;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                z.o0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                l30Var.X1.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
