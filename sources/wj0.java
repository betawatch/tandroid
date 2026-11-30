// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wj0 extends koa {
    public final Context r;
    public final int s;

    public wj0(Context context) {
        super(new ba3[1], new uj0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // koa
    public final da3 g() {
        return new uj0(this);
    }

    @Override // w93
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // koa
    public final z93 i(ba3 ba3Var, da3 da3Var, boolean z) {
        uj0 uj0Var = (uj0) da3Var;
        ByteBuffer byteBuffer = ba3Var.c;
        byteBuffer.getClass();
        yye.p(byteBuffer.hasArray());
        yye.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = xec.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    ip4 ip4Var = ba3Var.a;
                    if (ip4Var != null) {
                        int i4 = ip4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = ip4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            uj0Var.a = yz.f(byteBuffer.remaining(), i, byteBuffer.array());
            uj0Var.timeUs = ba3Var.e;
            return null;
        } catch (e08 e) {
            return new en5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new en5(e2);
        }
    }
}
