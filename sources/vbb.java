// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class vbb {
    public static d45 b;
    public static d45 c;
    public static d45 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static upb i;
    public static int j;
    public static BitmapDrawable m;
    public static final d45[] a = new d45[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final rv o = new rv((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(era eraVar) {
        String M0 = ue6.M0(2131743445, null);
        if (M0.indexOf("…") <= 0) {
            eraVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        vfc vfcVar = new vfc();
        valueOf.setSpan(vfcVar, valueOf.length() - 1, valueOf.length(), 0);
        vfcVar.a = eraVar;
        vfcVar.n = true;
        eraVar.l(valueOf, false);
    }

    public static void b(TL_stories.StoryItem storyItem, TLRPC.User user) {
        if (user == null || storyItem.dialogId != dgc.h(dgc.t0).n || v(storyItem)) {
            return;
        }
        TL_stories.StoryViews storyViews = storyItem.views;
        if (storyViews == null) {
            storyViews = new TL_stories.TL_storyViews();
            storyItem.views = storyViews;
        }
        if (storyViews.views_count == 0) {
            storyViews.views_count = 1;
            storyViews.recent_viewers.add(Long.valueOf(user.id));
        }
    }

    public static void c(atb atbVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(gl.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int v0 = etb.v0(etb.d6, atbVar);
        if (j != v0) {
            j = v0;
            float B = gl.B(v0);
            if (B >= 0.721f) {
                e.setColor(yn2.f(0.2f, v0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(yn2.f(0.2f, v0, -1));
            } else {
                paint2.setColor(yn2.f(0.44f, v0, -1));
            }
        }
    }

    public static void d(atb atbVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(gl.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int v0 = etb.v0(!z ? etb.s8 : etb.M8, atbVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != v0) {
            iArr[z ? 1 : 0] = v0;
            float B = gl.B(v0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(yn2.f(0.2f, v0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(yn2.f(0.2f, v0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(yn2.f(0.44f, v0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ue6.a0(null, null, i2, objArr));
        zn2 zn2Var = new zn2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            zn2Var.I = 0.8f;
            zn2Var.J = 0.8f;
        } else {
            zn2Var.n = -1;
        }
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ue6.M0(2131744382, null));
        spannableStringBuilder.setSpan(new zn2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
        return spannableStringBuilder;
    }

    public static void g(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, float f4, float f5) {
        float f6;
        boolean z;
        float f7 = f3 - f2;
        if (f2 >= f4 || f3 >= f4 + f7) {
            f6 = f2;
            z = false;
        } else {
            f6 = f2;
            canvas.drawArc(rectF, f6, Math.min(f3, f4) - f2, false, paint);
            z = true;
        }
        float max = Math.max(f6, f5);
        float min = Math.min(f3, f4 + 360.0f);
        if (min >= max) {
            canvas.drawArc(rectF, max, min - max, false, paint);
        } else {
            if (z) {
                return;
            }
            if (f6 <= f4 || f3 >= f5) {
                canvas.drawArc(rectF, f6, f7, false, paint);
            }
        }
    }

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, sbb sbbVar) {
        i(j2, canvas, imageReceiver, dgc.h(dgc.t0).e() != j2 && fg7.s1(dgc.t0).O1().J(j2), sbbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x044d, code lost:
    
        if (r1 != 1) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0263, code lost:
    
        if (r35.B == 1.0f) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04ae A[LOOP:0: B:184:0x04aa->B:186:0x04ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x046d  */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, sbb sbbVar) {
        int r2;
        int i2;
        float V1;
        float f2;
        int i3;
        ebb ebbVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        sbb sbbVar2;
        boolean z2;
        ebb ebbVar2;
        ImageReceiver imageReceiver3;
        sbb sbbVar3;
        RectF rectF2;
        boolean z3;
        boolean z4;
        kq5 kq5Var;
        float f7;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        float O;
        float f8;
        float f9;
        float A;
        boolean z5;
        boolean z6;
        ?? r9;
        float f10;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        float O2;
        float f11;
        float A2;
        d45 d45Var;
        float A3;
        ebb O1 = fg7.s1(dgc.t0).O1();
        boolean z7 = sbbVar.b;
        boolean z8 = sbbVar.E;
        RectF rectF3 = sbbVar.F;
        if (sbbVar.x != j2) {
            sbbVar.x = j2;
            sbbVar.g();
            z7 = false;
        }
        boolean z9 = O1.j.get(j2, 0) == 1;
        boolean z10 = ae2.b0(dgc.t0, j2) && !sbbVar.D;
        boolean z11 = sbbVar.r ? !O1.h.isEmpty() : z;
        if (sbbVar.d != null) {
            O1.D(sbbVar.c, j2);
            z9 = false;
        }
        if (z9) {
            if (O1.J(j2)) {
                i2 = 3;
                z7 = false;
                r2 = 2;
            } else {
                r2 = r(O1, j2);
                i2 = 3;
                z7 = false;
            }
        } else if (z11) {
            if (sbbVar.a) {
                r2 = 2;
            } else {
                r2 = O1.D(sbbVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(O1, j2);
            i2 = r2;
        }
        int i6 = sbbVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = sbbVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z7 = true;
            }
            if (i2 == 3) {
                sbbVar.q = r2;
                sbbVar.t = 0.0f;
            }
            if (z7) {
                sbbVar.A = i7;
                sbbVar.y = i2;
                sbbVar.B = 0.0f;
            } else {
                sbbVar.y = i2;
                sbbVar.B = 1.0f;
            }
        }
        h51 h51Var = sbbVar.H;
        float a2 = h51Var != null ? h51Var.a(0.08f) : 1.0f;
        if (sbbVar.C != z9 && z9) {
            sbbVar.K = 1.0f;
            sbbVar.L = false;
        }
        sbbVar.C = z9;
        if (sbbVar.y == 0 && sbbVar.B == 1.0f) {
            imageReceiver.k0(rectF3);
            canvas.save();
            canvas.scale(a2, a2, rectF3.centerX(), rectF3.centerY());
            imageReceiver.h(canvas, null);
            canvas.restore();
            return;
        }
        int save = canvas.save();
        if (a2 != 1.0f) {
            canvas.scale(a2, a2, rectF3.centerX(), rectF3.centerY());
        }
        float f12 = O1.G(sbbVar.x) ? sbbVar.e : 0.0f;
        float f13 = sbbVar.B;
        if (f13 != 1.0f) {
            f13 = q53.f.getInterpolation(f13);
        }
        float f14 = f13;
        if (!z8 || sbbVar.v) {
            int i8 = sbbVar.A;
            int i9 = sbbVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? gl.M(3.0f) : i8 == 1 ? gl.M(4.0f) : 0;
            int i10 = sbbVar.y;
            int i11 = sbbVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            V1 = gl.V1(sbbVar.B, M, i10 == 2 ? gl.M(3.0f) : i10 == 1 ? gl.M(4.0f) : 0);
        } else {
            V1 = 0.0f;
        }
        RectF rectF4 = n;
        if (V1 == 0.0f) {
            imageReceiver.k0(rectF3);
        } else {
            rectF4.set(rectF3);
            rectF4.inset(V1, V1);
            imageReceiver.k0(rectF4);
        }
        if (f12 > 0.0f) {
            f4 = 1.0f;
            ebbVar = O1;
            rectF = rectF4;
            f2 = V1;
            i3 = save;
            f3 = f12;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - gl.M(15.0f), rectF4.top - gl.M(15.0f), rectF4.right + gl.M(15.0f), rectF4.bottom + gl.M(15.0f), or7.d4, 31);
        } else {
            f2 = V1;
            i3 = save;
            ebbVar = O1;
            f3 = f12;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = sbbVar.A;
        d45[] d45VarArr = a;
        if ((i12 == 1 && sbbVar.B != f4) || sbbVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                d45Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                d45Var = c;
            } else {
                t(imageReceiver, z8);
                d45Var = d45VarArr[z8 ? 1 : 0];
            }
            boolean z12 = sbbVar.A == 1 && sbbVar.B != f4;
            float f15 = (!z8 || sbbVar.v) ? 0.0f : -gl.M(4.0f);
            if (z12) {
                A3 = (gl.M(5.0f) * f14) + f15;
                d45Var.c.setAlpha((int) ((f4 - f14) * sbbVar.u * 255.0f));
            } else {
                d45Var.c.setAlpha((int) (sbbVar.u * 255.0f * f14));
                A3 = nf4.A(f4, f14, gl.M(5.0f), f15);
            }
            float f16 = A3 + sbbVar.G;
            rectF.set(rectF3);
            rectF.inset(f16, f16);
            View view = imageReceiver.e;
            j(canvas2, sbbVar, d45Var.c, z10);
        }
        int i13 = sbbVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (sbbVar.y != 2) {
            imageReceiver2 = imageReceiver;
            sbbVar2 = sbbVar;
            z2 = z10;
            ebbVar2 = ebbVar;
            if ((sbbVar2.A == i5 || sbbVar2.B == 1.0f) && sbbVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                sbbVar3 = sbbVar2;
                rectF2 = rectF;
                z3 = true;
                z4 = false;
            } else {
                if (sbbVar2.q == 1) {
                    t(imageReceiver2, z8);
                    paint = d45VarArr[z8 ? 1 : 0].c;
                } else if (z8) {
                    d(sbbVar2.J, sbbVar2.o);
                    paint = paintArr[sbbVar2.o ? 1 : 0];
                } else {
                    c(sbbVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f14 * 255.0f));
                if (sbbVar2.a) {
                    paint2 = t(imageReceiver2, z8);
                    paint2.setAlpha((int) (sbbVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (sbbVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (sbbVar2.u * 255.0f));
                    c(sbbVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (sbbVar2.a) {
                    if (z8 && !sbbVar2.v) {
                        O = gl.O(3.5f);
                        f8 = -O;
                    }
                    f8 = 0.0f;
                } else {
                    if (z8 && !sbbVar2.v) {
                        O = gl.O(2.7f);
                        f8 = -O;
                    }
                    f8 = 0.0f;
                }
                if (sbbVar2.A != i5 || sbbVar2.B == 1.0f) {
                    paint.setAlpha((int) (sbbVar2.u * 255.0f * f14));
                    f9 = 1.0f;
                    A = nf4.A(1.0f, f14, gl.M(5.0f), f8);
                } else {
                    A = (gl.M(7.0f) * f14) + f8;
                    paint.setAlpha((int) ((1.0f - f14) * sbbVar2.u * 255.0f));
                    f9 = 1.0f;
                }
                float f17 = A + sbbVar2.G;
                rectF.set(rectF3);
                rectF.inset(f17, f17);
                boolean z13 = sbbVar2.a;
                if (z13 && sbbVar2.y == i5) {
                    float f18 = sbbVar2.t;
                    if (f18 != f9) {
                        float f19 = f18 + f5;
                        sbbVar2.t = f19;
                        if (f19 > f9) {
                            sbbVar2.t = f9;
                            f10 = f9;
                        } else {
                            f10 = f19;
                        }
                        float f20 = sbbVar2.e;
                        sbbVar2.e = f9 - f10;
                        m(canvas2, ebbVar2, imageReceiver2, sbbVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        sbbVar3 = sbbVar2;
                        sbbVar3.e = f20;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                        rectF2 = rectF;
                        kq5Var = null;
                        z3 = true;
                        z4 = false;
                        imageReceiver3.h(canvas2, kq5Var);
                        sbbVar3.w = f3 > 0.5f ? z3 : z4;
                        if (f12 > 0.0f) {
                            float f21 = f2 + sbbVar3.G;
                            rectF2.set(rectF3);
                            rectF2.inset(f21, f21);
                            k(f3, 0.0f, canvas2, rectF2, imageReceiver3.R0);
                        }
                        f7 = sbbVar3.B;
                        if (f7 != 1.0f) {
                            float f22 = (gl.t / 250.0f) + f7;
                            sbbVar3.B = f22;
                            if (f22 > 1.0f) {
                                sbbVar3.B = 1.0f;
                            }
                            if (imageReceiver3.e != null) {
                                imageReceiver3.invalidate();
                                imageReceiver3.e.invalidate();
                            }
                        }
                        if (i3 != 0) {
                            canvas2.restoreToCount(i3);
                            return;
                        }
                        return;
                    }
                }
                sbbVar3 = sbbVar2;
                Paint paint9 = paint3;
                Paint paint10 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z13) {
                    int D = ebbVar2.D(0, sbbVar3.x);
                    if (D == 2) {
                        paint2 = paint10;
                    } else if (D == i5) {
                        paint2 = paint9;
                    }
                    View view2 = imageReceiver3.e;
                    z5 = sbbVar3.L;
                    float f23 = sbbVar3.K;
                    if (z5) {
                        z4 = false;
                        float f24 = f23 - 0.016f;
                        sbbVar3.K = f24;
                        if (f24 < 0.0f) {
                            sbbVar3.K = 0.0f;
                            z3 = true;
                            sbbVar3.L = true;
                            sbbVar3.M += 1.152f;
                            view2.invalidate();
                            z6 = sbbVar3.L;
                            float f25 = sbbVar3.M;
                            float f26 = sbbVar3.K;
                            if (z6) {
                                float f27 = 360.0f * f26;
                                rectF2 = rectF;
                                canvas.drawArc(rectF2, f25, f27, false, paint2);
                            } else {
                                float f28 = f26 * (-360.0f);
                                rectF2 = rectF;
                                canvas.drawArc(rectF2, f25 + 360.0f, f28, false, paint2);
                            }
                            for (r9 = z4; r9 < 16; r9++) {
                                float f29 = (((float) r9) * 22.5f) + 10.0f;
                                canvas.drawArc(rectF2, sbbVar3.M + f29, ((22.5f + f29) - 10.0f) - f29, false, paint2);
                            }
                            canvas2 = canvas;
                        }
                    } else {
                        float f30 = f23 + 0.016f;
                        sbbVar3.K = f30;
                        if (f30 >= 1.0f) {
                            sbbVar3.K = 1.0f;
                            z4 = false;
                            sbbVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    sbbVar3.M += 1.152f;
                    view2.invalidate();
                    z6 = sbbVar3.L;
                    float f252 = sbbVar3.M;
                    float f262 = sbbVar3.K;
                    if (z6) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z5 = sbbVar3.L;
                float f232 = sbbVar3.K;
                if (z5) {
                }
                z3 = true;
                sbbVar3.M += 1.152f;
                view22.invalidate();
                z6 = sbbVar3.L;
                float f2522 = sbbVar3.M;
                float f2622 = sbbVar3.K;
                if (z6) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
            }
            kq5Var = null;
            imageReceiver3.h(canvas2, kq5Var);
            sbbVar3.w = f3 > 0.5f ? z3 : z4;
            if (f12 > 0.0f) {
            }
            f7 = sbbVar3.B;
            if (f7 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z14 = i13 == 2 && sbbVar.B != f6;
        if (z8) {
            d(sbbVar.J, sbbVar.o);
            paint5 = paintArr[sbbVar.o ? 1 : 0];
        } else {
            c(sbbVar.J);
            paint5 = e;
        }
        Paint paint11 = paint5;
        if (sbbVar.a) {
            paint6 = t(imageReceiver, z8);
            paint6.setAlpha((int) (sbbVar.u * 255.0f));
            Paint o3 = o(imageReceiver);
            o3.setAlpha((int) (sbbVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (sbbVar.u * 255.0f));
            c(sbbVar.J);
            paint8 = o3;
            paint7 = q3;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (sbbVar.a) {
            if (z8 && !sbbVar.v) {
                O2 = gl.O(3.5f);
                f11 = -O2;
            }
            f11 = 0.0f;
        } else {
            if (z8 && !sbbVar.v) {
                O2 = gl.O(2.7f);
                f11 = -O2;
            }
            f11 = 0.0f;
        }
        if (z14) {
            A2 = (gl.M(5.0f) * f14) + f11;
            paint11.setAlpha((int) ((1.0f - f14) * sbbVar.u * 255.0f));
        } else {
            paint11.setAlpha((int) (sbbVar.u * 255.0f * f14));
            A2 = nf4.A(1.0f, f14, gl.M(5.0f), f11);
        }
        float f31 = A2 + sbbVar.G;
        rectF.set(rectF3);
        rectF.inset(f31, f31);
        imageReceiver2 = imageReceiver;
        sbbVar2 = sbbVar;
        z2 = z10;
        if (sbbVar.a) {
            ebbVar2 = ebbVar;
            m(canvas2, ebbVar2, imageReceiver2, sbbVar2, paint11, paint6, paint7, paint8, z2);
        } else {
            ebbVar2 = ebbVar;
            View view3 = imageReceiver2.e;
            j(canvas2, sbbVar2, paint11, z2);
        }
        if (sbbVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        sbbVar3 = sbbVar2;
        rectF2 = rectF;
        z3 = true;
        z4 = false;
        kq5Var = null;
        imageReceiver3.h(canvas2, kq5Var);
        sbbVar3.w = f3 > 0.5f ? z3 : z4;
        if (f12 > 0.0f) {
        }
        f7 = sbbVar3.B;
        if (f7 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, sbb sbbVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(gl.M(0.5f), gl.M(0.5f));
            canvas.drawRoundRect(rectF2, gl.M(18.0f), gl.M(18.0f), paint);
            return;
        }
        float f2 = sbbVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new upb(ue6.M0(2131748571, null), 9.66f, gl.o());
        }
        if (g == null) {
            Paint paint = new Paint(1);
            g = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        if (h == null) {
            h = new Paint(1);
        }
        if (f == null) {
            f = new RectF();
        }
        h.setColor(etb.p1(f2, etb.w0(null, etb.fl, false)));
        float V1 = gl.V1(f3, gl.M(4.66f), gl.M(7.0f));
        float j2 = i.j() + V1 + V1;
        float V12 = gl.V1(f3, gl.M(15.0f), gl.M(18.0f));
        float M = gl.M(2.0f);
        canvas.save();
        float f4 = j2 / 2.0f;
        float f5 = 0.8f * V12;
        float f6 = V12 * 0.2f;
        f.set((rectF.centerX() - f4) - M, (rectF.bottom - f5) - M, rectF.centerX() + f4 + M, rectF.bottom + f6 + M);
        float S1 = gl.S1(0.7f, 1.0f, f2);
        canvas.scale(S1, S1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        gl.f3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - f4, rectF.bottom - f5, rectF.centerX() + f4, rectF.bottom + f6);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            upb upbVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            upbVar.c(rectF5.left + V1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, sbb sbbVar, boolean z) {
        if (z) {
            float height = rectF.height() * 0.32f;
            float f4 = ((((int) f2) / 90) * 90) + 90;
            float f5 = (-199.0f) + f4;
            Path path = q;
            path.rewind();
            path.addRoundRect(rectF, height, height, Path.Direction.CW);
            Matrix matrix = r;
            matrix.reset();
            matrix.postRotate(f4, rectF.centerX(), rectF.centerY());
            path.transform(matrix);
            PathMeasure pathMeasure = s;
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength();
            Path path2 = t;
            path2.reset();
            pathMeasure.getSegment(((f2 - f5) / 360.0f) * length, length * ((f3 - f5) / 360.0f), path2, true);
            path2.rLineTo(0.0f, 0.0f);
            canvas.drawPath(path2, paint);
            return;
        }
        if (!sbbVar.k) {
            if (sbbVar.l) {
                float f6 = sbbVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, sbbVar.g, sbbVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -sbbVar.i, sbbVar.j);
                return;
            }
        }
        boolean z2 = sbbVar.m;
        if (!z2 && !sbbVar.l) {
            float f7 = sbbVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (sbbVar.l) {
            float f8 = sbbVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = sbbVar.f;
            g(canvas, rectF, paint, f2, f3, (-f9) / 2.0f, f9 / 2.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d8, code lost:
    
        if (r13.stories.get(r3).close_friends != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019a, code lost:
    
        if (r4 == 1) goto L105;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(Canvas canvas, ebb ebbVar, ImageReceiver imageReceiver, sbb sbbVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        sbb sbbVar2 = sbbVar;
        atb atbVar = sbbVar2.J;
        boolean z2 = sbbVar2.E;
        c(atbVar);
        d(sbbVar2.J, sbbVar2.o);
        long j2 = sbbVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? ebbVar.D(0, j2) : ebbVar.D(0, sbbVar2.x);
        int i3 = 2;
        sbbVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        TL_stories.PeerStories x = ebbVar.x(sbbVar2.x);
        ArrayList arrayList = ebbVar.h;
        if (x == null) {
            x = ebbVar.y(sbbVar2.x);
        }
        TL_stories.PeerStories peerStories = x;
        int size = sbbVar2.r ? arrayList.size() : (peerStories == null || peerStories.stories.size() == 1) ? 1 : peerStories.stories.size();
        Paint[] paintArr = k;
        if (D == 2) {
            o(imageReceiver);
            paint5 = b.c;
        } else if (D == 3) {
            q(imageReceiver);
            paint5 = c.c;
        } else if (D == 1) {
            t(imageReceiver, z2);
            paint5 = a[z2 ? 1 : 0].c;
        } else {
            paint5 = z2 ? paintArr[sbbVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = sbbVar2.x;
            TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) ebbVar.i.f(j3);
            if (peerStories2 == null) {
                peerStories2 = ebbVar.y(j3);
            }
            if (peerStories2 != null) {
                if (j3 != dgc.h(ebbVar.a).e() || Utilities.x((Collection) ebbVar.b.f(j3))) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= peerStories2.stories.size()) {
                            break;
                        }
                        TL_stories.StoryItem storyItem = peerStories2.stories.get(i4);
                        if (storyItem != null) {
                            if (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                i2 = 2;
                                break;
                            } else if (storyItem.id > peerStories2.max_read_id) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
                i2 = 1;
            }
            Paint paint8 = i2 == 2 ? paint3 : paint7 == b.c ? paint4 : i2 == 1 ? paint2 : paint;
            l(canvas, rectF2, paint8, -90.0f, 90.0f, sbbVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, sbbVar, z);
            float f2 = sbbVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, sbbVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, sbbVar, z);
            paint7.setAlpha(or7.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * sbbVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (sbbVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(peerStories.max_read_id, ebbVar.f.get(sbbVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[sbbVar2.o ? 1 : 0] : e;
            if (sbbVar2.r) {
                int D2 = ebbVar.D(i2, bh3.n(((TL_stories.PeerStories) arrayList.get((size - 1) - i5)).peer));
                if (D2 != i3) {
                    if (D2 != 3) {
                    }
                    paint10 = paint3;
                }
                paint10 = paint4;
            } else {
                if (i5 < peerStories.stories.size()) {
                    if (peerStories.stories.get(i5).justUploaded || peerStories.stories.get(i5).id > max) {
                        if (!(peerStories.stories.get(i5).media instanceof TLRPC.TL_messageMediaVideoStream)) {
                        }
                        paint10 = paint3;
                    }
                }
                paint10 = paint2;
            }
            float f6 = (i5 * f3) - 90.0f;
            float f7 = f6 + f3;
            float f8 = f6 + f5;
            float f9 = f7 - f5;
            Paint paint11 = paint9;
            int i6 = max;
            int i7 = i5;
            Paint paint12 = paint10;
            RectF rectF3 = rectF;
            l(canvas, rectF3, paint12, f8, f9, sbbVar, z);
            RectF rectF4 = rectF3;
            if (sbbVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - sbbVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, sbbVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(or7.d4);
            }
            i5 = i7 + 1;
            sbbVar2 = sbbVar;
            rectF = rectF4;
            paint9 = paint6;
            max = i6;
            i2 = 0;
            i3 = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aw0 n(TL_stories.PeerStories peerStories, Runnable runnable) {
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        aw0 aw0Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        if (peerStories == null || peerStories.stories.isEmpty() || bh3.n(peerStories.peer) == dgc.h(dgc.t0).n) {
            runnable.run();
            return null;
        }
        ebb ebbVar = fg7.s1(dgc.t0).e0;
        int i2 = ebbVar.f.get(bh3.n(peerStories.peer));
        int i3 = 0;
        while (true) {
            if (i3 >= peerStories.stories.size()) {
                storyItem = null;
                break;
            }
            if (peerStories.stories.get(i3).id > i2) {
                storyItem = peerStories.stories.get(i3);
                break;
            }
            i3++;
        }
        if (storyItem == null) {
            storyItem = peerStories.stories.get(0);
        }
        TL_stories.StoryItem storyItem2 = storyItem;
        TLRPC.MessageMedia messageMedia2 = storyItem2.media;
        if (messageMedia2 == null) {
            photo = null;
        } else {
            if (messageMedia2.document != null) {
                ud4.H(dgc.t0);
                File L = ud4.L(storyItem2.media.document, "", false, true);
                if (L != null && L.exists()) {
                    runnable.run();
                    return null;
                }
                ud4.H(dgc.t0);
                File L2 = ud4.L(storyItem2.media.document, "", true, true);
                if (L2 != null) {
                    try {
                        int lastIndexOf = L2.getName().lastIndexOf(".");
                        if (lastIndexOf > 0) {
                            File file = new File(L2.getParentFile(), L2.getName().substring(0, lastIndexOf) + ".temp");
                            if (file.exists() && file.length() > 0) {
                                runnable.run();
                                return null;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                long n2 = bh3.n(peerStories.peer);
                aw0Var = new aw0();
                aw0Var.b = false;
                aw0Var.a = n2;
                aw0Var.c = ebbVar;
                aw0Var.d = new w1b((Object) aw0Var, (Object) runnable, (byte) 23);
                Runnable[] runnableArr = {r2};
                w1b w1bVar = new w1b((Object) runnableArr, (Object) aw0Var, (byte) 24);
                gl.e3(w1bVar, 3000L);
                rbb rbbVar = new rbb(runnableArr, aw0Var);
                aw0Var.e = rbbVar;
                rbbVar.A1 = true;
                rbbVar.I();
                String s2 = s();
                messageMedia = storyItem2.media;
                if (messageMedia == null) {
                    TLRPC.Document document = messageMedia.document;
                    if (document != null) {
                        ((rbb) aw0Var.e).Z(iq5.b(document), s2.concat("_pframe"), null, null, null, 0L, null, storyItem2, 0);
                        return aw0Var;
                    }
                    photo2 = messageMedia.photo;
                } else {
                    photo2 = null;
                }
                if (photo2 != null || (arrayList2 = photo2.sizes) == null) {
                    ((w1b) aw0Var.d).run();
                    return null;
                }
                ((rbb) aw0Var.e).Y(null, null, iq5.i(ud4.x(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, storyItem2, 0);
                return aw0Var;
            }
            photo = messageMedia2.photo;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            runnable.run();
            return null;
        }
        TLRPC.PhotoSize x = ud4.x(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
        ud4.H(dgc.t0);
        File L3 = ud4.L(x, "", false, true);
        if (L3 != null && L3.exists()) {
            runnable.run();
            return null;
        }
        long n22 = bh3.n(peerStories.peer);
        aw0Var = new aw0();
        aw0Var.b = false;
        aw0Var.a = n22;
        aw0Var.c = ebbVar;
        aw0Var.d = new w1b((Object) aw0Var, (Object) runnable, (byte) 23);
        Runnable[] runnableArr2 = {w1bVar};
        w1b w1bVar2 = new w1b((Object) runnableArr2, (Object) aw0Var, (byte) 24);
        gl.e3(w1bVar2, 3000L);
        rbb rbbVar2 = new rbb(runnableArr2, aw0Var);
        aw0Var.e = rbbVar2;
        rbbVar2.A1 = true;
        rbbVar2.I();
        String s22 = s();
        messageMedia = storyItem2.media;
        if (messageMedia == null) {
        }
        if (photo2 != null) {
        }
        ((w1b) aw0Var.d).run();
        return null;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            d45 d45Var = new d45();
            b = d45Var;
            d45Var.a = true;
            d45Var.b = true;
            d45Var.d(etb.w0(null, etb.cl, false), etb.w0(null, etb.dl, false), 0, 0);
            b.c.setStrokeWidth(gl.O(2.0f));
            b.c.setStyle(Paint.Style.STROKE);
            b.c.setStrokeCap(Paint.Cap.ROUND);
        }
        b.b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return b.c;
    }

    public static Drawable p() {
        BitmapDrawable bitmapDrawable = m;
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        Bitmap createBitmap = Bitmap.createBitmap(360, or7.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(yn2.o(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            d45 d45Var = new d45();
            c = d45Var;
            d45Var.a = true;
            d45Var.b = true;
            d45Var.d(etb.w0(null, etb.el, false), etb.w0(null, etb.fl, false), 0, 0);
            c.c.setStrokeWidth(gl.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return c.c;
    }

    public static int r(ebb ebbVar, long j2) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = dgc.t0;
        if (j2 <= 0) {
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j2));
            if (M0 == null || (tL_recentStory = M0.stories_max_id) == null || tL_recentStory.max_id <= 0 || M0.stories_unavailable) {
                return 0;
            }
            int i3 = ebbVar.f.get(j2, 0);
            TLRPC.TL_recentStory tL_recentStory3 = M0.stories_max_id;
            if (tL_recentStory3.live) {
                return 3;
            }
            return tL_recentStory3.max_id > i3 ? 1 : 2;
        }
        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j2));
        if (j2 == dgc.h(dgc.t0).n || X1 == null || (tL_recentStory2 = X1.stories_max_id) == null || tL_recentStory2.max_id <= 0 || X1.stories_unavailable) {
            return 0;
        }
        int i4 = ebbVar.f.get(j2, 0);
        TLRPC.TL_recentStory tL_recentStory4 = X1.stories_max_id;
        if (tL_recentStory4.live) {
            return 3;
        }
        return tL_recentStory4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(gl.c1().x, gl.c1().y) / gl.p);
        return nf4.n(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        d45[] d45VarArr = a;
        if (d45VarArr[z ? 1 : 0] == null) {
            d45 d45Var = new d45();
            d45VarArr[z ? 1 : 0] = d45Var;
            d45Var.a = true;
            d45Var.b = true;
            if (z) {
                d45Var.d(etb.w0(null, etb.al, false), etb.w0(null, etb.bl, false), 0, 0);
            } else {
                d45Var.d(etb.w0(null, etb.Yk, false), etb.w0(null, etb.Zk, false), 0, 0);
            }
            d45VarArr[z ? 1 : 0].c.setStrokeWidth(gl.O(2.0f));
            d45VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            d45VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        d45VarArr[z ? 1 : 0].b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return d45VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? ue6.M0(2131744316, null) : ue6.M0(2131743445, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        vfc vfcVar = new vfc();
        valueOf.setSpan(vfcVar, valueOf.length() - 1, valueOf.length(), 0);
        vfcVar.a = textView;
        vfcVar.n = false;
        return valueOf;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        return storyItem != null && ConnectionsManager.getInstance(dgc.t0).getCurrentTime() > storyItem.expire_date + 86400;
    }

    public static boolean w(int i2, TL_stories.StoryItem storyItem) {
        return ConnectionsManager.getInstance(i2).getCurrentTime() > storyItem.expire_date;
    }

    public static void x(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        TL_stories.StoryItem storyItem2;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.Z(iq5.c(ud4.x(document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), storyItem.media.document), "320_320", null, null, hq5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new thb(storyItem));
                return;
            } else {
                storyItem2 = storyItem;
                photo = messageMedia.photo;
            }
        } else {
            storyItem2 = storyItem;
            photo = null;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
            Bitmap createBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(yn2.f(0.2f, -16777216, -1));
            imageReceiver.f0(createBitmap);
            imageReceiver.a(new thb(storyItem2));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
            return;
        }
        TL_stories.StoryItem storyItem3 = storyItem2;
        imageReceiver.Y(null, null, iq5.i(ud4.x(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, hq5.i(photo.sizes), 0L, null, storyItem3, 0);
        imageReceiver.a(new thb(storyItem3));
    }

    public static void y(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            imageReceiver.Z(iq5.c(ud4.x(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, hq5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.Y(null, null, iq5.i(ud4.x(arrayList, 1000, false, null, false), photo), "100_100", null, null, hq5.i(photo.sizes), 0L, null, storyItem, 0);
        }
    }
}
