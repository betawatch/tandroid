// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wk0 extends soa {
    public final Context r;
    public final int s;

    public wk0(Context context) {
        super(new ab3[1], new uk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // soa
    public final cb3 g() {
        return new uk0(this);
    }

    @Override // va3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // soa
    public final ya3 i(ab3 ab3Var, cb3 cb3Var, boolean z) {
        uk0 uk0Var = (uk0) cb3Var;
        ByteBuffer byteBuffer = ab3Var.c;
        byteBuffer.getClass();
        kze.p(byteBuffer.hasArray());
        kze.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = ifc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    np4 np4Var = ab3Var.a;
                    if (np4Var != null) {
                        int i4 = np4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = np4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            uk0Var.a = y00.f(byteBuffer.remaining(), i, byteBuffer.array());
            uk0Var.timeUs = ab3Var.e;
            return null;
        } catch (q08 e) {
            return new zn5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new zn5(e2);
        }
    }
}
