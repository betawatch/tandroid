// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class w69 extends ImageView {
    public HashMap a;
    public t69 b;
    public u69 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.stop();
        }
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        t69 t69Var = this.b;
        return t69Var != null && t69Var.l0;
    }

    public final void d() {
        t69 t69Var = this.b;
        if (t69Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (t69Var != null) {
                t69Var.start();
            }
            u69 u69Var = this.c;
            if (u69Var != null) {
                u69Var.w0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new t69(i, gl.M(i2), gl.M(i3), false, iArr));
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
        iq5 iq5Var;
        String str;
        ?? r1;
        boolean z;
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        u69 u69Var2 = new u69(this);
        this.c = u69Var2;
        u69Var2.A1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            iq5Var = iq5.g(str2);
            str = nf4.n(i, i2, "_");
        } else {
            iq5Var = null;
            str = null;
        }
        TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.Y(iq5.b(document), i + "_" + i2 + "_lastframe", iq5.c(x, document), nf4.n(i, i2, "_"), iq5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                jlb d = rq3.d(document.thumbs, etb.m6, 0.2f, false);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                r1 = 0;
                this.c.Y(iq5.b(document), i + "_" + i2 + "", iq5.c(x, document), nf4.n(i, i2, "_"), iq5Var, str, d, 0L, null, document, 1);
                u69 u69Var3 = this.c;
                u69Var3.S0 = true;
                u69Var3.p0(this);
                z = this.d;
                u69 u69Var4 = this.c;
                if (z) {
                    u69Var4.M(r1);
                } else {
                    u69Var4.M(1);
                    u69 u69Var5 = this.c;
                    u69Var5.v0 = true;
                    u69Var5.u0 = true;
                }
                u69 u69Var6 = this.c;
                Integer num = this.h;
                u69Var6.m0(num == null ? num.intValue() : 7);
                this.c.C1 = r1;
                setImageDrawable(new v69(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.I();
                return;
            }
            u69 u69Var7 = this.c;
            iq5 b = iq5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (iq5Var == null) {
                iq5Var = iq5.c(x, document);
            }
            u69Var7.Z(b, str3, iq5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        u69 u69Var32 = this.c;
        u69Var32.S0 = true;
        u69Var32.p0(this);
        z = this.d;
        u69 u69Var42 = this.c;
        if (z) {
        }
        u69 u69Var62 = this.c;
        Integer num2 = this.h;
        u69Var62.m0(num2 == null ? num2.intValue() : 7);
        this.c.C1 = r1;
        setImageDrawable(new v69(this, i, i2));
        if (this.e) {
        }
    }

    public t69 getAnimatedDrawable() {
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
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.L(i, str);
        }
    }

    public final void i() {
        t69 t69Var = this.b;
        if (t69Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (t69Var != null) {
                t69Var.stop();
            }
            u69 u69Var = this.c;
            if (u69Var != null) {
                u69Var.x0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.stop();
        }
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
        }
    }

    public void setAnimation(t69 t69Var) {
        if (this.b == t69Var) {
            return;
        }
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
            this.c = null;
        }
        this.b = t69Var;
        t69Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                t69 t69Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                t69Var2.s.put(str, num);
                t69Var2.B();
            }
            this.b.j();
        }
        this.b.E(true);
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
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.O(true, f);
        }
    }

    public void c() {
    }
}
