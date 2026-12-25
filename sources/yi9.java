// default package

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class yi9 extends ImageView {
    public HashMap a;
    public vi9 b;
    public wi9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.stop();
        }
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        vi9 vi9Var = this.b;
        return vi9Var != null && vi9Var.m0;
    }

    public final void d() {
        vi9 vi9Var = this.b;
        if (vi9Var == null && this.c == null) {
            return;
        }
        this.f = true;
        if (this.e) {
            if (vi9Var != null) {
                vi9Var.start();
            }
            wi9 wi9Var = this.c;
            if (wi9Var != null) {
                wi9Var.v0(false);
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new vi9(i, cn.M(i2), cn.M(i3), false, iArr));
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
        tz5 tz5Var;
        String str;
        ?? r1;
        boolean z;
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
            this.c = null;
        }
        if (document == null) {
            return;
        }
        wi9 wi9Var2 = new wi9(this);
        this.c = wi9Var2;
        wi9Var2.C1 = true;
        String str2 = document.localThumbPath;
        if (str2 != null) {
            tz5Var = tz5.g(str2);
            str = pl4.o(i, i2, "_");
        } else {
            tz5Var = null;
            str = null;
        }
        TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
        if (this.n) {
            this.c.X(tz5.b(document), i + "_" + i2 + "_lastframe", tz5.c(y, document), pl4.o(i, i2, "_"), tz5Var, str, null, 0L, null, document, 1);
        } else {
            if (!"video/webm".equals(document.mime_type)) {
                jzb d = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                r1 = 0;
                this.c.X(tz5.b(document), i + "_" + i2 + "", tz5.c(y, document), pl4.o(i, i2, "_"), tz5Var, str, d, 0L, null, document, 1);
                wi9 wi9Var3 = this.c;
                wi9Var3.V0 = true;
                wi9Var3.o0(this);
                z = this.d;
                wi9 wi9Var4 = this.c;
                if (z) {
                    wi9Var4.L(r1);
                } else {
                    wi9Var4.L(1);
                    wi9 wi9Var5 = this.c;
                    wi9Var5.y0 = true;
                    wi9Var5.x0 = true;
                }
                wi9 wi9Var6 = this.c;
                Integer num = this.h;
                wi9Var6.l0(num == null ? num.intValue() : 7);
                this.c.E1 = r1;
                setImageDrawable(new xi9(this, i, i2));
                if (this.e) {
                    return;
                }
                this.c.H();
                return;
            }
            wi9 wi9Var7 = this.c;
            tz5 b = tz5.b(document);
            String str3 = i + "_" + i2 + "_g";
            if (tz5Var == null) {
                tz5Var = tz5.c(y, document);
            }
            wi9Var7.Y(b, str3, tz5Var, str, null, document.size, null, document, 1);
        }
        r1 = 0;
        wi9 wi9Var32 = this.c;
        wi9Var32.V0 = true;
        wi9Var32.o0(this);
        z = this.d;
        wi9 wi9Var42 = this.c;
        if (z) {
        }
        wi9 wi9Var62 = this.c;
        Integer num2 = this.h;
        wi9Var62.l0(num2 == null ? num2.intValue() : 7);
        this.c.E1 = r1;
        setImageDrawable(new xi9(this, i, i2));
        if (this.e) {
        }
    }

    public vi9 getAnimatedDrawable() {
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
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.M(i, str);
        }
    }

    public final void i() {
        vi9 vi9Var = this.b;
        if (vi9Var == null && this.c == null) {
            return;
        }
        this.f = false;
        if (this.e) {
            if (vi9Var != null) {
                vi9Var.stop();
            }
            wi9 wi9Var = this.c;
            if (wi9Var != null) {
                wi9Var.w0();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.H();
            if (this.f) {
                this.c.v0(false);
            }
        }
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.stop();
        }
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
        }
    }

    public void setAnimation(vi9 vi9Var) {
        if (this.b == vi9Var) {
            return;
        }
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
            this.c = null;
        }
        this.b = vi9Var;
        vi9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                vi9 vi9Var2 = this.b;
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                vi9Var2.s.put(str, num);
                vi9Var2.C();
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
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.l0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.P(true, f);
        }
    }

    public void c() {
    }
}
