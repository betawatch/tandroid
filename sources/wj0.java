// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wj0 extends rpa {
    public final Context r;
    public final int s;

    public wj0(Context context) {
        super(new ea3[1], new uj0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // rpa
    public final ga3 g() {
        return new uj0(this);
    }

    @Override // z93
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // rpa
    public final ca3 i(ea3 ea3Var, ga3 ga3Var, boolean z) {
        uj0 uj0Var = (uj0) ga3Var;
        ByteBuffer byteBuffer = ea3Var.c;
        byteBuffer.getClass();
        u0f.p(byteBuffer.hasArray());
        u0f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = egc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    np4 np4Var = ea3Var.a;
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
            uj0Var.a = yz.f(byteBuffer.remaining(), i, byteBuffer.array());
            uj0Var.timeUs = ea3Var.e;
            return null;
        } catch (l18 e) {
            return new io5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new io5(e2);
        }
    }
}
