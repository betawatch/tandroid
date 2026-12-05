// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class x89 extends ImageView {
    public HashMap a;
    public u89 b;
    public v89 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.stop();
        }
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        u89 u89Var = this.b;
        return u89Var != null && u89Var.l0;
    }

    public final void d() {
        u89 u89Var = this.b;
        if (u89Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (u89Var != null) {
                u89Var.start();
            }
            v89 v89Var = this.c;
            if (v89Var != null) {
                v89Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new u89(i, pl.M(i2), pl.M(i3), false, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0113  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, int i2, TLRPC.Document document) {
        lr5 lr5Var;
        String str;
        ?? r1;
        boolean z;
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        v89 v89Var2 = new v89(this);
        this.c = v89Var2;
        v89Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            lr5Var = lr5.g(str2);
            str = tg4.n(i, i2, "_");
        } else {
            lr5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(lr5.b(document), i + "_" + i2 + "_lastframe", lr5.c(x, document), tg4.n(i, i2, "_"), lr5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                pnb d = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(lr5.b(document), i + "_" + i2 + "", lr5.c(x, document), tg4.n(i, i2, "_"), lr5Var, str, d, 0L, null, document, 1);
                v89 v89Var3 = this.c;
                v89Var3.S0 = true;
                v89Var3.p0(this);
                z = this.d;
                v89 v89Var4 = this.c;
                if (z) {
                    v89Var4.M(r1);
                } else {
                    v89Var4.M(1);
                    v89 v89Var5 = this.c;
                    v89Var5.v0 = true;
                    v89Var5.u0 = true;
                }
                v89 v89Var6 = this.c;
                Integer num = this.h;
                v89Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new w89(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            v89 v89Var7 = this.c;
            lr5 b = lr5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (lr5Var == null) {
                lr5Var = lr5.c(x, document);
            }
            v89Var7.Z(b, str3, lr5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        v89 v89Var32 = this.c;
        v89Var32.S0 = true;
        v89Var32.p0(this);
        z = this.d;
        v89 v89Var42 = this.c;
        if (z) {
        }
        v89 v89Var62 = this.c;
        Integer num2 = this.h;
        v89Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new w89(this, i, i2));
        if (this.e) {
        }
    }

    public u89 getAnimatedDrawable() {
        return this.b;
    }

    public ImageReceiver getImageReceiver() {
        return this.c;
    }

    public final void h(int i, String str) {
        HashMap hashMap = this.a;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.a = hashMap;
        }
        hashMap.put(str, Integer.valueOf(i));
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.M(i, str);
        }
    }

    public final void i() {
        u89 u89Var = this.b;
        if (u89Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (u89Var != null) {
                u89Var.stop();
            }
            v89 v89Var = this.c;
            if (v89Var != null) {
                v89Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.stop();
        }
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
        }
    }

    public void setAnimation(u89 u89Var) {
        if (this.b == u89Var) {
            return;
        }
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
            this.c = null;
        }
        this.b = u89Var;
        u89Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                u89 u89Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                u89Var2.s.put(str, num);
                u89Var2.C();
            }
            this.b.j();
        }
        this.b.F(true);
        setImageDrawable(this.b);
    }

    public void setAutoRepeat(boolean z) {
        this.d = z;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.b = null;
    }

    public void setLayerNum(Integer num) {
        this.h = num;
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.P(true, f);
        }
    }

    public void c() {
    }
}
