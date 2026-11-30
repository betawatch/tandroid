// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class z88 extends vk5 {
    public final mm d;
    public final mm e;
    public final he1 f;
    public final mm h;
    public final mm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ r98 w;
    public final /* synthetic */ jgb x;
    public final /* synthetic */ t98 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z88(t98 t98Var, Context context, r98 r98Var, jgb jgbVar) {
        super(context);
        this.y = t98Var;
        this.w = r98Var;
        this.x = jgbVar;
        v43 v43Var = v43.f;
        this.d = new mm(150L, this, v43Var);
        this.e = new mm(150L, this, v43Var);
        this.f = new he1(32, lq7.m1, lq7.O3);
        mm mmVar = new mm(this);
        this.h = mmVar;
        mm mmVar2 = new mm(this);
        this.n = mmVar2;
        mmVar.g = 500L;
        mmVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        s9b s9bVar;
        TL_stories.StoryItem storyItem2;
        int i;
        TLRPC.UserFull Y1;
        float hideInterfaceAlpha;
        float f;
        float i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        float f8;
        float f9;
        int i4;
        int i5;
        float f10;
        float f11;
        Paint paint;
        int i6;
        float f12;
        igb igbVar;
        igb igbVar2;
        t98 t98Var = this.y;
        float f13 = t98Var.y1;
        x88 x88Var = t98Var.Z0;
        c30 c30Var = t98Var.C2;
        s98 s98Var = t98Var.E1;
        nl nlVar = t98Var.U0;
        if (nlVar.E() || ((s98Var.e && c30Var.a) || (s98Var.f && c30Var.a))) {
            t98 t98Var2 = s98Var.k;
            TL_stories.PeerStories peerStories = t98Var2.k1;
            jgb jgbVar = t98Var2.z0;
            if (peerStories == null && (peerStories = t98Var2.I1.x(t98Var2.r1)) == null && (Y1 = ef7.s1(t98Var2.s2).Y1(t98Var2.r1)) != null) {
                peerStories = Y1.stories;
            }
            if (t98Var2.A1 && (storyItem2 = s98Var.a) != null && peerStories != null && ((!pab.v(storyItem2) && ((i = s98Var.a.id) > peerStories.max_read_id || i > t98Var2.I1.f.get(t98Var2.r1, 0))) || t98Var2.s1)) {
                TL_stories.PeerStories peerStories2 = jgbVar.Q0;
                z9b z9bVar = t98Var2.I1;
                if (peerStories2 == null) {
                    long j = t98Var2.r1;
                    TL_stories.StoryItem storyItem3 = s98Var.a;
                    TL_stories.PeerStories x = z9bVar.x(j);
                    if (x == null) {
                        x = z9bVar.y(j);
                    }
                    if (z9bVar.X(x, storyItem3, false)) {
                        jgbVar.c1 = true;
                    }
                } else if (z9bVar.X(peerStories2, s98Var.a, true)) {
                    jgbVar.c1 = true;
                }
            } else if (t98Var2.A1 && (storyItem = s98Var.a) != null && (s9bVar = jgbVar.O0) != null && s9bVar.r(storyItem.id)) {
                jgbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = t98Var.getHideInterfaceAlpha();
        if (s98Var.e) {
            igb igbVar3 = (igb) c30Var.c;
            if (igbVar3 != null) {
                i2 = Utilities.i(igbVar3.getPlaybackProgress(t98Var.H2), 1.0f, 0.0f);
                if (c30Var.a && x88Var != null) {
                    x88Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (t98Var.H1 || !t98Var.A1 || t98Var.J1 || t98Var.K1 || t98Var.L1 || !nlVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(t98Var.M0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = t98Var.N0;
            if (j2 == 0 || t98Var.Z2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (t98Var.M0 <= 0 && currentTimeMillis - j2 > 0 && x88Var != null) {
                    x88Var.e();
                }
                t98Var.M0 = (currentTimeMillis - t98Var.N0) + t98Var.M0;
            }
            t98Var.N0 = currentTimeMillis;
            i2 = Utilities.i(t98Var.M0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (c30Var != null && (igbVar2 = (igb) c30Var.c) != null) {
            f2 = igbVar2.currentSeek;
        }
        f2 = i2;
        if (!t98Var.O0 && i2 == 1.0f && ((!s98Var.e || !t98Var.Z2) && !t98Var.B2)) {
            t98Var.O0 = true;
            post(new a68(this, (byte) 4));
        }
        jgb jgbVar2 = this.x;
        s9b s9bVar2 = jgbVar2.O0;
        if (s9bVar2 == null || s9bVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            npf npfVar = t98Var.g1;
            if (npfVar == null) {
                npfVar = new npf((byte) 3);
                t98Var.g1 = npfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - t98Var.T3) * f * f13;
            int i7 = t98Var.B1;
            f3 = 1.0f;
            int g = jgbVar2.O0.g();
            f5 = 2.0f;
            q98 q98Var = t98Var.e1;
            f6 = 8.0f;
            hn hnVar = (hn) npfVar.d;
            int i8 = (g << 12) + i7;
            if (npfVar.a != i8) {
                npfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) npfVar.b).append((CharSequence) "/").append((CharSequence) npfVar.c).append((CharSequence) String.valueOf(g));
                hnVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = q98Var.getY();
            ff0 ff0Var = q98Var.b;
            float top = ((hnVar.e / 2.0f) + (y + ff0Var.getTop())) - 1.0f;
            ff0Var.setRightPadding((int) hnVar.c());
            canvas.translate((ff0Var.getRightDrawableWidth() + (ff0Var.getTextWidth() + (ff0Var.getLeft() + (q98Var.getLeft() + hl.M(4.0f))))) - Utilities.j(((ff0Var.getRightDrawableWidth() + ff0Var.getTextWidth()) + r0) - ff0Var.getWidth(), r0, 0), top);
            float M = hl.M(8.0f);
            float M2 = hl.M(2.0f);
            hl.P.set(-M, -M2, hnVar.c() + M, hnVar.e + M2);
            hnVar.C = (int) (f14 * 160.0f);
            hnVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, hl.M(f6) - (hl.M(f6) * t98Var.T3));
        boolean z = s98Var.e && (igbVar = (igb) c30Var.c) != null && igbVar.isBuffering();
        boolean z2 = t98Var.B2;
        boolean z3 = z2 && s98Var != null && s98Var.e && jgbVar2.l0;
        float d = t98Var.F2.d(!z2 || z3);
        bcb bcbVar = t98Var.f1;
        int measuredWidth = getMeasuredWidth();
        int i9 = t98Var.C1;
        int i10 = t98Var.D1;
        float f15 = (f3 - t98Var.T3) * f13;
        TextPaint textPaint = bcbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (bcbVar.i != i9) {
                bcbVar.g = 0.0f;
                bcbVar.h = true;
            }
            bcbVar.i = i9;
            r98 r98Var = bcbVar.a;
            Paint paint2 = r98Var.a;
            Paint paint3 = r98Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? hl.M(f3) : hl.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - hl.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, hl.M(f3));
            float d2 = bcbVar.b.d(z3);
            if (d2 > 0.0f) {
                float S1 = hl.S1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(hl.M(3.0f), 0.0f, hl.M(f3), xrb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - bcbVar.f) / f5) - bcbVar.e, hl.V1(d2, hl.M(f4), hl.M(16.0f)));
                bcbVar.d.draw(canvas);
                canvas.restore();
                i2 = S1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + hl.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float S12 = hl.S1(min, hl.O(f5), d2);
                        if (i11 > i9 || i11 != i9) {
                            f7 = d;
                            f8 = min;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            f10 = f16;
                            f11 = f3;
                        } else {
                            f8 = min;
                            RectF rectF = hl.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, hl.S1(hl.O(f5), hl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = bcbVar.h;
                                float f17 = bcbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    bcbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        bcbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    bcbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        bcbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) irb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(hl.S1(rectF.left, hl.M(5.0f) + (i12 * i4), d2), i4 - hl.M(5.0f), hl.M(5.0f));
                                rectF.right = Utilities.i(hl.S1(rectF.right, ((i12 + 1) * i4) - hl.M(5.0f), d2), i4 - hl.M(5.0f), hl.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, S12, S12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = hl.P;
                        rectF2.set(M5, 0.0f, f10, hl.S1(hl.O(f5), hl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(hl.S1(rectF2.left, hl.M(5.0f) + (i13 * i4), d2), i4 - hl.M(5.0f), hl.M(5.0f));
                            rectF2.right = Utilities.i(hl.S1(rectF2.right, ((i13 + 1) * i4) - hl.M(5.0f), d2), i4 - hl.M(5.0f), hl.M(5.0f));
                        }
                        rectF2.right = hl.S1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, S12, S12, paint);
                        i11++;
                        min = f8;
                        i2 = f9;
                        measuredWidth = i4;
                        i10 = i5;
                        d = f7;
                    }
                }
                f7 = d;
                f8 = min;
                f9 = i2;
                i4 = measuredWidth;
                i5 = i10;
                i11++;
                min = f8;
                i2 = f9;
                measuredWidth = i4;
                i10 = i5;
                d = f7;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:227:0x01d0, code lost:
    
        if (((igb) r2.c).paused != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a3, code lost:
    
        if (r4.p() != false) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ff  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        r98 r98Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        fw3 fw3Var;
        y6a y6aVar;
        boolean z2;
        float f5;
        boolean z3;
        mm mmVar;
        boolean E;
        j15 j15Var;
        igb igbVar;
        qcb qcbVar;
        Canvas canvas2 = canvas;
        t98 t98Var = this.y;
        z88 z88Var = t98Var.S0;
        x88 x88Var = t98Var.Z0;
        s98 s98Var = t98Var.E1;
        nl nlVar = t98Var.U0;
        c30 c30Var = t98Var.C2;
        d98 d98Var = t98Var.A0;
        if (!t98Var.A1) {
            t98Var.e1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = t98Var.S2;
        r98 r98Var2 = this.w;
        if (z4) {
            canvas2.drawColor(fn2.f(0.2f, -16777216, -1));
        } else {
            if (((ix) c30Var.e) != null || (x88Var != null && (((qcbVar = x88Var.b) != null && (qcbVar.x || qcbVar.s)) || x88Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            nh8 nh8Var = t98Var.N2;
            if (nh8Var.n) {
                canvas2.save();
                float f6 = nh8Var.O;
                float f7 = nh8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, nh8Var.o + nh8Var.s, nh8Var.p + nh8Var.t);
                float f9 = nh8Var.o;
                float f10 = nh8Var.J;
                float f11 = nh8Var.A;
                canvas2.translate((f10 * f11) + f9, (nh8Var.K * f11) + nh8Var.p);
            }
            if (((ix) c30Var.e) != null) {
                if (c30Var.a || ((fc6) c30Var.b) != null) {
                    if (!nlVar.B()) {
                        r98Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        r98Var2.f.draw(canvas2);
                    }
                    nlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    nlVar.h(canvas2, null);
                    if (t98Var.A1) {
                        jgb jgbVar = this.x;
                        boolean z5 = jgbVar.a;
                        if (z5 && (igbVar = (igb) c30Var.c) != null && igbVar.paused && igbVar.playerStubBitmap != null && igbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((igb) c30Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((igb) c30Var.c).playerStubBitmap.getHeight());
                            igb igbVar2 = (igb) c30Var.c;
                            canvas2.drawBitmap(igbVar2.playerStubBitmap, 0.0f, 0.0f, igbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (j15Var = t98Var.w3) != null && canvas2 == j15Var.s;
                            if (!z5 || (t98Var.R0 && !jgbVar.H0 && !z6)) {
                                ((ix) c30Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = t98Var.O2;
                    mm mmVar2 = this.h;
                    mmVar = this.n;
                    if (z3) {
                        mmVar2.e(true, f5);
                        mmVar.e(true, f5);
                    }
                    if (s98Var.f) {
                        fc6 fc6Var = (fc6) c30Var.b;
                        if (fc6Var != null) {
                            if (!c30Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (s98Var.e) {
                        if (((ix) c30Var.e) != null) {
                            igb igbVar3 = (igb) c30Var.c;
                            if (igbVar3 != null) {
                                if (c30Var.a) {
                                    if (igbVar3.progress == 0.0f) {
                                        if (igbVar3 != null) {
                                            if (igbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = nlVar.E();
                    }
                    mmVar2.e(false, (t98Var.A1 || E || s98Var.b != null) ? 0.0f : 1.0f);
                    mmVar.e(false, mmVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (mmVar.c > 0.0f) {
                        RectF rectF = hl.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (mmVar.c * 255.0f);
                        he1 he1Var = this.f;
                        he1Var.a.setAlpha(i);
                        he1Var.c.setAlpha(i);
                        he1Var.f = getMeasuredWidth() << 1;
                        he1Var.n = 1.3f;
                        he1Var.a(hl.M(10.0f), canvas2, rectF, this);
                    }
                    t98Var.O2 = false;
                } else {
                    invalidate();
                }
            }
            if (s98Var.d) {
                canvas2.drawColor(fn2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = t98Var.O2;
                mm mmVar22 = this.h;
                mmVar = this.n;
                if (z3) {
                }
                if (s98Var.f) {
                }
                mmVar22.e(false, (t98Var.A1 || E || s98Var.b != null) ? 0.0f : 1.0f);
                mmVar.e(false, mmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (mmVar.c > 0.0f) {
                }
                t98Var.O2 = false;
            } else {
                if (!nlVar.B()) {
                    r98Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    r98Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                nlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                nlVar.h(canvas2, null);
                canvas2.restore();
                z3 = t98Var.O2;
                mm mmVar222 = this.h;
                mmVar = this.n;
                if (z3) {
                }
                if (s98Var.f) {
                }
                mmVar222.e(false, (t98Var.A1 || E || s98Var.b != null) ? 0.0f : 1.0f);
                mmVar.e(false, mmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (mmVar.c > 0.0f) {
                }
                t98Var.O2 = false;
            }
        }
        if (d98Var.getAlpha() > 0.0f) {
            if (d98Var.getAlpha() == 1.0f) {
                canvas2.save();
                r98Var = r98Var2;
                z2 = false;
            } else {
                z2 = false;
                r98Var = r98Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, d98Var.getMeasuredWidth(), d98Var.getMeasuredHeight(), (int) (d98Var.getAlpha() * 255.0f), 31);
            }
            x88Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r98Var = r98Var2;
            r15 = 0;
        }
        if (!t98Var.P0 && nlVar.E()) {
            t98Var.P0 = true;
            t98Var.invalidate();
        }
        hideInterfaceAlpha = t98Var.getHideInterfaceAlpha();
        Drawable drawable = r98Var.d;
        Paint paint = r98Var.c;
        Drawable drawable2 = r98Var.e;
        drawable.setAlpha(lq7.d4);
        r98Var.d.draw(canvas2);
        if (t98Var.s1 || !t98Var.n2 || d98Var.getVisibility() == 0) {
            if (d98Var.getVisibility() == 0) {
                int M = hl.M(72.0f);
                int top = d98Var.getTop() + ((int) (d98Var.getTextTop() - hl.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / hl.M(60.0f) > 0.0f && d98Var.w0 && d98Var.r0.getBottom() - d98Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (d98Var.getTop() + ((int) (d98Var.getMaxTop() - hl.M(24.0f))))) / hl.M(60.0f) > 0.0f) {
                        t98Var.W2 = true;
                    }
                    f = 0.0f;
                } else if (t98Var.X2) {
                    t98Var.X2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (d98Var.getTop() + ((int) (d98Var.getMaxTop() - hl.M(24.0f))))) / hl.M(60.0f) > 0.0f) {
                        t98Var.W2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (d98Var.getProgressToBlackout() == 0.0f) {
                        t98Var.W2 = r15;
                    }
                }
                float e = this.e.e(r15, t98Var.W2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(fn2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !s98Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(fn2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || d98Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (d98Var.t0) {
                        d98Var.t0 = r15;
                        d98Var.invalidate();
                    }
                    if (d98Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (d98Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(d98Var.getX(), d98Var.getY() - d98Var.getScrollY());
                    d98Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (d98Var.t0 != z7) {
                    d98Var.t0 = z7;
                    d98Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = t98Var.c1;
                if (f3 != 0.0f || (y6aVar = t98Var.b1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = t98Var.q3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    z6a z6aVar = y6aVar.f;
                    ImageReceiver imageReceiver = y6aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (y6aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        y6aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = z6aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (hl.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (hl.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (z6aVar.K / 2.0f), (imageReceiver.x() - (hl.M(8.0f) * f13)) - y6aVar.c.getHeight());
                        y6aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !t98Var.w2 ? f4 : 0.0f);
                if (t98Var.A1) {
                    boolean z8 = (d98Var.getVisibility() == 0 && (t98Var.W2 || d98Var.w0)) ? z : r15;
                    t98Var.Z2 = (d98Var.getVisibility() != 0 || d98Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    jgb jgbVar2 = ((agb) t98Var.G1).d;
                    jgbVar2.L0 = z8;
                    jgbVar2.U();
                    ((agb) t98Var.G1).d.m1 = t98Var.Z2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                fw3Var = t98Var.a1;
                if (fw3Var == null) {
                    fw3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!s98Var.f) {
                int M2 = hl.M(t98Var.n2 ? 56.0f : 110.0f);
                if ((t98Var.s1 || !t98Var.n2) && d98Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, z88Var.getMeasuredHeight() - M2, getMeasuredWidth(), z88Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = t98Var.c1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !t98Var.w2 ? f4 : 0.0f);
        if (t98Var.A1) {
        }
        if (f2 <= 0.0f) {
        }
        fw3Var = t98Var.a1;
        if (fw3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fc6 fc6Var;
        t98 t98Var = this.y;
        c30 c30Var = t98Var.C2;
        if (!t98Var.A1 || t98Var.S2 || ((ix) c30Var.e) == null || (fc6Var = (fc6) c30Var.b) == null || !fc6Var.p() || !((ix) c30Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.Z0) {
            return true;
        }
        if (!this.r) {
            return super.drawChild(canvas, view, j);
        }
        w21 w21Var = w21.x;
        if (w21Var == null || view != w21Var.e) {
            return super.drawChild(canvas, view, j);
        }
        if (this.s) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y.a1.i();
        setTag(R.id.bulletin_delegate_tag, new s10(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t98 t98Var = this.y;
        t98Var.a1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        p98 p98Var = t98Var.G1;
        if (p98Var != null) {
            jgb jgbVar = ((agb) p98Var).d;
            jgbVar.Y0 = false;
            jgbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.o0.getLayoutParams();
        layoutParams.rightMargin = hl.M(42.0f);
        layoutParams.topMargin = hl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
