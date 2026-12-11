// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class zc0 extends Drawable {
    public static final int[][] L = {new int[]{-636796, -1090751, -612560, -35006}, new int[]{-693938, -690388, -11246, -22717}, new int[]{-8160001, -5217281, -36183, -1938945}, new int[]{-16133536, -10560448, -4070106, -8331477}, new int[]{-10569989, -14692629, -12191817, -14683687}, new int[]{-11694593, -13910017, -14622003, -15801871}, new int[]{-439392, -304000, -19910, -98718}};
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public Drawable K;
    public final TextPaint a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public r65 f;
    public boolean g;
    public StaticLayout h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    public byte n;
    public float o;
    public float p;
    public final StringBuilder q;
    public int r;
    public int s;
    public int t;
    public int u;
    public LinearGradient v;
    public boolean w;
    public boolean x;
    public int y;
    public final ewb z;

    public zc0(ewb ewbVar) {
        this.p = 1.0f;
        this.q = new StringBuilder(5);
        this.r = -1;
        this.w = true;
        this.x = false;
        this.y = ru7.d4;
        this.z = ewbVar;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(18.0f));
    }

    public static void a(String str, String str2, String str3, StringBuilder sb) {
        sb.setLength(0);
        if (str3 != null) {
            sb.append(str3);
            return;
        }
        if (str != null && str.length() > 0) {
            sb.append(t(str));
        }
        if (str2 != null && str2.length() > 0) {
            int lastIndexOf = str2.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str2 = str2.substring(lastIndexOf + 1);
            }
            sb.append("\u200c");
            sb.append(t(str2));
            return;
        }
        if (str == null || str.length() <= 0) {
            return;
        }
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) == ' ' && length != str.length() - 1 && str.charAt(length + 1) != ' ') {
                int length2 = sb.length();
                sb.append("\u200c");
                sb.append(t(str.substring(length2)));
                return;
            }
        }
    }

    public static int c(long j) {
        return jwb.x0(null, jwb.p8[d(j)], false);
    }

    public static int d(long j) {
        return (int) Math.abs(j % jwb.p8.length);
    }

    public static int e(int i) {
        float[] O0 = jwb.O0(5);
        Color.colorToHSV(i, O0);
        int i2 = (int) O0[0];
        if (i2 >= 345 || i2 < 29) {
            return 0;
        }
        if (i2 < 67) {
            return 1;
        }
        if (i2 < 140) {
            return 3;
        }
        if (i2 < 199) {
            return 4;
        }
        if (i2 < 234) {
            return 5;
        }
        return i2 < 301 ? 2 : 6;
    }

    public static String t(String str) {
        ArrayList j = ay3.j(str, null);
        return (j.isEmpty() || ((yx3) j.get(0)).a != 0) ? str.substring(0, str.offsetByCodePoints(0, Math.min(str.codePointCount(0, str.length()), 1))) : str.substring(0, ((yx3) j.get(0)).b);
    }

    public final int b() {
        boolean z = this.g;
        int i = this.d;
        if (!z) {
            return i;
        }
        hwb i2 = jwb.I.i(false);
        return jwb.B(jwb.I, i2 != null ? i2.c : 0, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0231  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        char c;
        byte b;
        Drawable[] drawableArr;
        Drawable drawable;
        float M;
        float f;
        r65 r65Var;
        int i;
        int w0;
        int w02;
        Rect bounds = getBounds();
        if (bounds == null) {
            return;
        }
        int width = bounds.width();
        boolean z = this.G;
        ewb ewbVar = this.z;
        if (z) {
            int i2 = this.J;
            int i3 = hxb.b;
            if (i2 != i3) {
                this.J = i3;
                try {
                    if (this.d == this.H && this.e == this.I) {
                        byte b2 = this.n;
                        if (b2 == 13) {
                            w0 = jwb.x0(null, jwb.P9, false);
                        } else if (b2 == 2) {
                            w0 = jwb.w0(jwb.N7, ewbVar);
                        } else {
                            if (b2 == 27 || b2 == 12 || b2 == 1 || b2 == 14) {
                                w0 = jwb.w0(jwb.K7, ewbVar);
                                w02 = jwb.w0(jwb.L7, ewbVar);
                            } else if (b2 == 20) {
                                w0 = jwb.w0(jwb.Wk, ewbVar);
                                w02 = jwb.w0(jwb.Xk, ewbVar);
                            } else {
                                this.G = false;
                            }
                            this.H = w0;
                            this.d = w0;
                            this.I = w02;
                            this.e = w02;
                        }
                        w02 = w0;
                        this.H = w0;
                        this.d = w0;
                        this.I = w02;
                        this.e = w02;
                    } else {
                        this.G = false;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
        if (this.B) {
            int i4 = this.F;
            int i5 = hxb.b;
            if (i4 != i5) {
                this.F = i5;
                if (this.n == 0 && this.d == this.D && this.e == this.E && (i = this.C) >= 0) {
                    int[] iArr = jwb.p8;
                    c = '\r';
                    if (i < iArr.length) {
                        int w03 = jwb.w0(iArr[i], ewbVar);
                        this.D = w03;
                        this.d = w03;
                        int w04 = jwb.w0(jwb.q8[this.C], ewbVar);
                        this.E = w04;
                        this.e = w04;
                        int o = vo2.o(jwb.w0(jwb.J7, ewbVar), this.y);
                        TextPaint textPaint = this.a;
                        textPaint.setColor(o);
                        Paint paint = jwb.p0;
                        if (!this.c && (r65Var = this.f) != null) {
                            r65Var.b(bounds.left, bounds.top, r0 + width, r7 + width);
                            paint = this.f.c;
                        } else if (this.b) {
                            int o2 = vo2.o(b(), this.y);
                            boolean z2 = this.g;
                            int i6 = this.e;
                            if (z2) {
                                hwb i7 = jwb.I.i(false);
                                i6 = jwb.B(jwb.I, i7 != null ? i7.c : 0, i6);
                            }
                            int o3 = vo2.o(i6, this.y);
                            if (this.v == null || this.s != bounds.height() || this.t != o2 || this.u != o3) {
                                int height = bounds.height();
                                this.s = height;
                                this.t = o2;
                                this.u = o3;
                                this.v = new LinearGradient(0.0f, 0.0f, 0.0f, height, o2, o3, Shader.TileMode.CLAMP);
                            }
                            paint.setShader(this.v);
                            paint.setAlpha(this.y);
                        } else {
                            paint.setShader(null);
                            paint.setColor(vo2.o(b(), this.y));
                        }
                        canvas.save();
                        canvas.translate(bounds.left, bounds.top);
                        if (this.w) {
                            if (this.x) {
                                canvas.save();
                                float f2 = width / 2.0f;
                                canvas.rotate(-45.0f, f2, f2);
                            }
                            if (this.r > 0) {
                                RectF rectF = am.P;
                                float f3 = width;
                                rectF.set(0.0f, 0.0f, f3, f3);
                                float f4 = this.r;
                                canvas.drawRoundRect(rectF, f4, f4, paint);
                            } else {
                                float f5 = width / 2.0f;
                                canvas.drawCircle(f5, f5, f5, paint);
                            }
                            if (this.x) {
                                canvas.restore();
                            }
                        }
                        b = this.n;
                        if (b == 2) {
                            if (this.o != 0.0f) {
                                int i8 = jwb.M7;
                                paint.setColor(vo2.o(jwb.w0(i8, ewbVar), this.y));
                                float f6 = width / 2.0f;
                                canvas.drawCircle(f6, f6, this.o * f6, paint);
                                if (jwb.C1) {
                                    z99 z99Var = jwb.u1;
                                    z99Var.a0 = true;
                                    z99Var.M(jwb.x0(null, i8, true), "Arrow1");
                                    jwb.u1.M(jwb.x0(null, i8, true), "Arrow2");
                                    jwb.u1.j();
                                    jwb.C1 = false;
                                }
                            } else if (!jwb.C1) {
                                z99 z99Var2 = jwb.u1;
                                z99Var2.a0 = true;
                                z99Var2.M(this.d, "Arrow1");
                                jwb.u1.M(this.d, "Arrow2");
                                jwb.u1.j();
                                jwb.C1 = true;
                            }
                            z99 z99Var3 = jwb.u1;
                            int i9 = z99Var3.b;
                            int i10 = z99Var3.c;
                            int i11 = (width - i9) / 2;
                            int i12 = (width - i10) / 2;
                            canvas.save();
                            jwb.u1.setBounds(i11, i12, i9 + i11, i10 + i12);
                            jwb.u1.draw(canvas);
                            canvas.restore();
                        } else if (b != 0 || this.K != null) {
                            Drawable drawable2 = this.K;
                            if (drawable2 == null) {
                                drawable2 = b == 1 ? jwb.q0[0] : b == 4 ? jwb.q0[2] : b == 5 ? jwb.q0[3] : b == 6 ? jwb.q0[4] : b == 7 ? jwb.q0[5] : b == 8 ? jwb.q0[6] : b == 9 ? jwb.q0[7] : b == 10 ? jwb.q0[8] : b == 3 ? jwb.q0[10] : b == 12 ? jwb.q0[11] : b == 14 ? jwb.q0[12] : b == 15 ? jwb.q0[c] : b == 16 ? jwb.q0[14] : b == 19 ? jwb.q0[15] : b == 18 ? jwb.q0[16] : b == 20 ? jwb.q0[17] : b == 21 ? jwb.q0[18] : b == 22 ? jwb.q0[19] : b == 23 ? jwb.q0[21] : b == 24 ? jwb.q0[20] : b == 25 ? jwb.q0[22] : b == 26 ? jwb.q0[23] : b == 27 ? jwb.q0[24] : jwb.q0[9];
                            }
                            if (drawable2 != null) {
                                int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * this.p);
                                int intrinsicHeight = (int) (drawable2.getIntrinsicHeight() * this.p);
                                int i13 = (width - intrinsicWidth) / 2;
                                int i14 = (width - intrinsicHeight) / 2;
                                drawable2.setBounds(i13, i14, intrinsicWidth + i13, intrinsicHeight + i14);
                                int i15 = this.y;
                                if (i15 != 255) {
                                    drawable2.setAlpha(i15);
                                    drawable2.draw(canvas);
                                    drawable2.setAlpha(ru7.d4);
                                } else {
                                    drawable2.draw(canvas);
                                }
                            }
                        } else if (!this.m || (drawable = (drawableArr = jwb.q0)[1]) == null) {
                            if (this.A) {
                                this.A = false;
                                StringBuilder sb = this.q;
                                if (sb.length() > 0) {
                                    CharSequence m = ay3.m(sb.toString().toUpperCase(), textPaint.getFontMetricsInt(), true, null, 0);
                                    StaticLayout staticLayout = this.h;
                                    if (staticLayout == null || !TextUtils.equals(m, staticLayout.getText())) {
                                        try {
                                            StaticLayout staticLayout2 = new StaticLayout(m, textPaint, am.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                            this.h = staticLayout2;
                                            if (staticLayout2.getLineCount() > 0) {
                                                this.k = this.h.getLineLeft(0);
                                                this.i = this.h.getLineWidth(0);
                                                this.j = this.h.getLineBottom(0);
                                            }
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                        }
                                    }
                                } else {
                                    this.h = null;
                                }
                            }
                            if (this.h != null) {
                                float f7 = width;
                                float M2 = f7 / am.M(50.0f);
                                float f8 = f7 / 2.0f;
                                canvas.scale(M2, M2, f8, f8);
                                canvas.translate(((f7 - this.i) / 2.0f) - this.k, (f7 - this.j) / 2.0f);
                                this.h.draw(canvas);
                            }
                        } else {
                            int intrinsicWidth2 = drawable.getIntrinsicWidth();
                            int intrinsicHeight2 = drawableArr[1].getIntrinsicHeight();
                            if (this.l) {
                                f = intrinsicWidth2;
                                M = this.p;
                            } else {
                                if (intrinsicWidth2 > width - am.M(6.0f) || intrinsicHeight2 > width - am.M(6.0f)) {
                                    M = width / am.M(50.0f);
                                    f = intrinsicWidth2;
                                }
                                int i16 = (width - intrinsicWidth2) / 2;
                                int i17 = (width - intrinsicHeight2) / 2;
                                drawableArr[1].setBounds(i16, i17, intrinsicWidth2 + i16, intrinsicHeight2 + i17);
                                drawableArr[1].draw(canvas);
                            }
                            intrinsicWidth2 = (int) (f * M);
                            intrinsicHeight2 = (int) (intrinsicHeight2 * M);
                            int i162 = (width - intrinsicWidth2) / 2;
                            int i172 = (width - intrinsicHeight2) / 2;
                            drawableArr[1].setBounds(i162, i172, intrinsicWidth2 + i162, intrinsicHeight2 + i172);
                            drawableArr[1].draw(canvas);
                        }
                        canvas.restore();
                    }
                } else {
                    c = '\r';
                }
                this.B = false;
                int o4 = vo2.o(jwb.w0(jwb.J7, ewbVar), this.y);
                TextPaint textPaint2 = this.a;
                textPaint2.setColor(o4);
                Paint paint2 = jwb.p0;
                if (!this.c) {
                }
                if (this.b) {
                }
                canvas.save();
                canvas.translate(bounds.left, bounds.top);
                if (this.w) {
                }
                b = this.n;
                if (b == 2) {
                }
                canvas.restore();
            }
        }
        c = '\r';
        int o42 = vo2.o(jwb.w0(jwb.J7, ewbVar), this.y);
        TextPaint textPaint22 = this.a;
        textPaint22.setColor(o42);
        Paint paint22 = jwb.p0;
        if (!this.c) {
        }
        if (this.b) {
        }
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (this.w) {
        }
        b = this.n;
        if (b == 2) {
        }
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i) {
        this.n = i;
        this.x = false;
        this.c = false;
        this.b = false;
        if (i == 13) {
            int x0 = jwb.x0(null, jwb.P9, false);
            this.e = x0;
            this.d = x0;
        } else {
            ewb ewbVar = this.z;
            if (i == 2) {
                int w0 = jwb.w0(jwb.N7, ewbVar);
                this.e = w0;
                this.d = w0;
            } else if (i == 27 || i == 12 || i == 1 || i == 14) {
                this.b = true;
                this.d = jwb.w0(jwb.K7, ewbVar);
                this.e = jwb.w0(jwb.L7, ewbVar);
            } else if (i == 20) {
                this.x = true;
                this.b = true;
                this.d = jwb.w0(jwb.Wk, ewbVar);
                this.e = jwb.w0(jwb.Xk, ewbVar);
            } else if (i == 3) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(5L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(5L)], ewbVar);
            } else if (i == 25) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(2L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(2L)], ewbVar);
            } else if (i == 26) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(1L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(1L)], ewbVar);
            } else if (i == 4) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(5L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(5L)], ewbVar);
            } else if (i == 5) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(4L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(4L)], ewbVar);
            } else if (i == 6 || i == 23) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(3L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(3L)], ewbVar);
            } else if (i == 7 || i == 24) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(1L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(1L)], ewbVar);
            } else if (i == 8) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(0L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(0L)], ewbVar);
            } else if (i == 9) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(6L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(6L)], ewbVar);
            } else if (i == 10) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(5L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(5L)], ewbVar);
            } else if (i == 17) {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(5L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(5L)], ewbVar);
            } else if (i == 21) {
                this.c = true;
                r65 r65Var = this.f;
                if (r65Var == null) {
                    r65Var = new r65();
                    this.f = r65Var;
                }
                r65Var.d(-8160001, -5217281, -36183, -1938945);
            } else if (i == 22) {
                this.c = true;
                r65 r65Var2 = this.f;
                if (r65Var2 == null) {
                    r65Var2 = new r65();
                    this.f = r65Var2;
                }
                r65Var2.d(-11694593, -13910017, -14622003, -15801871);
            } else {
                this.b = true;
                this.d = jwb.w0(jwb.p8[d(4L)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(4L)], ewbVar);
            }
        }
        byte b = this.n;
        this.g = (b == 2 || b == 1 || b == 20 || b == 21 || b == 27 || b == 12 || b == 14) ? false : true;
        this.G = b == 13 || b == 2 || b == 27 || b == 12 || b == 1 || b == 14 || b == 20;
        this.H = this.d;
        this.I = this.e;
        this.J = hxb.b;
    }

    public final void g(int i) {
        this.b = false;
        this.c = false;
        this.e = i;
        this.d = i;
        this.g = false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h(int i, int i2) {
        this.b = true;
        this.c = false;
        this.d = i;
        this.e = i2;
        this.g = false;
    }

    public final void i(long j, String str, String str2) {
        j(j, str, str2, null);
    }

    public final void j(long j, String str, String str2, Integer num) {
        this.A = true;
        this.b = true;
        this.c = false;
        if (num != null) {
            r(num.intValue());
        } else {
            int i = jwb.p8[d(j)];
            ewb ewbVar = this.z;
            this.d = jwb.w0(i, ewbVar);
            this.e = jwb.w0(jwb.q8[d(j)], ewbVar);
            this.C = d(j);
            this.D = this.d;
            this.E = this.e;
            this.B = true;
            this.F = hxb.b;
        }
        this.g = j == 5;
        this.n = (byte) 0;
        this.m = false;
        if (str == null || str.length() == 0) {
            str = str2;
            str2 = null;
        }
        a(str, str2, null, this.q);
    }

    public final void k(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            q((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            p((TLRPC.Chat) tLObject);
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            m((TLRPC.ChatInvite) tLObject);
        }
    }

    public final void l(TLRPC.Chat chat) {
        p(chat);
    }

    public final void m(TLRPC.ChatInvite chatInvite) {
        String str = chatInvite.title;
        TLRPC.Chat chat = chatInvite.chat;
        j(0L, str, null, (chat == null || chat.color == null) ? null : Integer.valueOf(ve2.F(chat)));
    }

    public final void n(TLRPC.User user) {
        q(user);
    }

    public final void o(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            q((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            p((TLRPC.Chat) tLObject);
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            m((TLRPC.ChatInvite) tLObject);
        }
    }

    public final void p(TLRPC.Chat chat) {
        if (chat != null) {
            j(chat.id, chat.title, null, chat.color != null ? Integer.valueOf(ve2.F(chat)) : null);
        }
    }

    public final void q(TLRPC.User user) {
        if (user != null) {
            j(user.id, user.first_name, user.last_name, user.color != null ? Integer.valueOf(rjc.f(user)) : null);
            this.m = rjc.z(user);
        }
    }

    public final void r(int i) {
        r65 r65Var = this.f;
        if (r65Var != null) {
            this.b = false;
            this.c = true;
        } else {
            this.b = true;
            this.c = false;
        }
        int[][] iArr = L;
        ewb ewbVar = this.z;
        if (i < 14) {
            if (r65Var != null) {
                int[] iArr2 = iArr[d(i)];
                this.f.d(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                return;
            } else {
                long j = i;
                this.d = jwb.w0(jwb.p8[d(j)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(j)], ewbVar);
                return;
            }
        }
        li7 s1 = li7.s1(djc.t0);
        bi7 bi7Var = s1.H3;
        if (bi7Var == null || bi7Var.d(i) == null) {
            if (this.f != null) {
                int[] iArr3 = iArr[d(i)];
                this.f.d(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
                return;
            } else {
                long j2 = i;
                this.d = jwb.w0(jwb.p8[d(j2)], ewbVar);
                this.e = jwb.w0(jwb.q8[d(j2)], ewbVar);
                return;
            }
        }
        int f = s1.H3.d(i).f();
        if (this.f != null) {
            int[] iArr4 = iArr[e(f)];
            this.f.d(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
        } else {
            this.d = jwb.w0(jwb.p8[e(f)], ewbVar);
            this.e = jwb.w0(jwb.q8[e(f)], ewbVar);
        }
    }

    public final void s(int i) {
        this.a.setTextSize(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.y = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public zc0(int i, TLRPC.User user) {
        this((ewb) null);
        this.l = false;
        if (user != null) {
            j(user.id, user.first_name, user.last_name, null);
            this.m = rjc.z(user);
        }
    }

    public zc0(TLRPC.Chat chat) {
        this((ewb) null);
        this.l = false;
        p(chat);
    }

    public zc0() {
        this((ewb) null);
    }
}
