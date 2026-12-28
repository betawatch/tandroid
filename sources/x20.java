// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x20 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;

    public /* synthetic */ x20(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                j40Var.Q1 = !((Boolean) obj2).booleanValue();
                MediaController x = MediaController.x();
                v7 v7Var = j40Var.P1;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                x.k0(true, (floatValue * 2.8f) + 0.2f);
                break;
            default:
                j40Var.a2.setBackground(new BitmapDrawable((Bitmap) obj));
                break;
        }
    }
}
