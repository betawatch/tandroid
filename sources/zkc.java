// default package

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Point;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zkc implements d34 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public Object c;

    public zkc(MessageDigest messageDigest, int i) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.c = messageDigest;
        this.b = i;
    }

    public static long b(int i, boolean z, byte[] bArr) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    public final boolean a() {
        o44 o44Var;
        az1 az1Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.m4) {
            return (chatActivityEnterView.o4 || (az1Var = chatActivityEnterView.F0) == null || az1Var.length() <= 0) && (o44Var = chatActivityEnterView.V0.z0) != null && o44Var.b() > 0 && !chatActivityEnterView.Z3;
        }
        return false;
    }

    public final boolean c(Bitmap bitmap) {
        if (!this.a) {
            return true;
        }
        WeakReference weakReference = (WeakReference) this.c;
        if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            return ((bitmap == null || bitmap.isRecycled()) ? 0 : bitmap.getGenerationId()) != this.b;
        }
        return true;
    }

    public final void d() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        kua kuaVar = chatActivityEnterView.b2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.t4 = true;
            this.a = chatActivityEnterView.o4;
            chatActivityEnterView.o4 = true;
            yt7.e().k(yt7.l1, 1);
            int height = ((((kuaVar.getHeight() - ul.m) - ul.n) - ul.M(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.s4 = height;
            if (chatActivityEnterView.G2 == 2) {
                int M = ul.M(175.0f);
                Point point = ul.q;
                chatActivityEnterView.s4 = Math.min(height, M + (point.x > point.y ? chatActivityEnterView.n3 : chatActivityEnterView.m3));
            }
            if (chatActivityEnterView.H7 == null) {
                chatActivityEnterView.V0.getLayoutParams().height = chatActivityEnterView.s4;
            }
            chatActivityEnterView.V0.setLayerType(2, null);
            kuaVar.requestLayout();
            if (chatActivityEnterView.i6) {
                kuaVar.setForeground(new ec1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            e02 e02Var = chatActivityEnterView.O3;
            if (e02Var != null) {
                e02Var.b1();
            }
        }
    }

    public final long e(hd3 hd3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!hd3Var.c(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i4] & i3) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.b = i2;
            if (i2 == -1) {
                fpb.c("No valid varint length mask found");
                return 0L;
            }
            this.a = true;
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            hd3Var.c(bArr, 1, i5 - 1, false);
        }
        this.a = false;
        return b(this.b, z2, bArr);
    }

    public final void f(Bitmap bitmap) {
        this.c = bitmap != null ? new WeakReference(bitmap) : null;
        this.b = (bitmap == null || bitmap.isRecycled()) ? 0 : bitmap.getGenerationId();
        this.a = true;
    }

    public zkc() {
        this.c = new byte[8];
    }
}
