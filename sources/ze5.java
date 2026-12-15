// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ze5 extends jwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final /* synthetic */ sf5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = sf5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0072  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        hi5 hi5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        hi5 hi5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        int M;
        float f4;
        Shader.TileMode tileMode;
        sf5 sf5Var = this.e0;
        View view = sf5Var.w4;
        ArrayList arrayList2 = sf5Var.N3;
        mg5 mg5Var = sf5Var.R1;
        Paint paint = sf5Var.s2;
        kd5 kd5Var = sf5Var.a4;
        sd5 sd5Var = sf5Var.o4;
        od5 od5Var = sf5Var.P3;
        bf5 bf5Var = sf5Var.F1;
        boolean z3 = true;
        if (sf5Var.g4 || sf5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || bm.n0) {
            f = 1.0f;
        } else {
            if (sf5Var.C4 == null) {
                sf5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = doa.o();
                if (o == 1) {
                    M = bm.M(12.0f);
                } else if (o != 2) {
                    M = bm.M(15.0f);
                } else {
                    f4 = bm.p;
                    sf5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = doa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = sf5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    mg5Var.setBlurRoot(this);
                    RenderNode renderNode2 = sf5Var.C4;
                    float f6 = sf5Var.D4;
                    mg5Var.V0 = renderNode2;
                    mg5Var.W0 = f6;
                    lf6 lf6Var = sf5Var.g3;
                    lf6Var.d = this;
                    lf6Var.b = renderNode2;
                    lf6Var.c = f6;
                }
                f4 = M;
                sf5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = doa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = sf5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                mg5Var.setBlurRoot(this);
                RenderNode renderNode22 = sf5Var.C4;
                float f62 = sf5Var.D4;
                mg5Var.V0 = renderNode22;
                mg5Var.W0 = f62;
                lf6 lf6Var2 = sf5Var.g3;
                lf6Var2.d = this;
                lf6Var2.b = renderNode22;
                lf6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / sf5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / sf5Var.D4);
            sf5Var.g4 = true;
            sf5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = sf5Var.C4.beginRecording();
            float f7 = f / sf5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            sf5Var.C4.endRecording();
            sf5Var.g4 = false;
        }
        for (int i = 0; i < bf5Var.getChildCount(); i++) {
            View childAt = bf5Var.getChildAt(i);
            if (childAt instanceof hi5) {
                ((hi5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof zf5)) {
                if (childAt.getMeasuredWidth() != bf5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((bf5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (od5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < kd5Var.getChildCount(); i2++) {
                ((xf5) kd5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (kd5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.d0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < bf5Var.getChildCount()) {
                View childAt2 = bf5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof zf5) {
                        bf5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            zf5 zf5Var = (zf5) childAt2;
                            z2 = z3;
                            if (zf5Var.getRenderer() != od5Var.E) {
                                hashMap2.put(zf5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof hi5) {
                        bf5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            hi5 hi5Var3 = (hi5) childAt2;
                            hashMap2.put(hi5Var3.getParticipant(), hi5Var3);
                        }
                    }
                } else {
                    z2 = z3;
                }
                i3++;
                z3 = z2;
            }
            z = z3;
            int i4 = 0;
            while (i4 < kd5Var.getChildCount()) {
                xf5 xf5Var = (xf5) kd5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(xf5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(xf5Var.getParticipant());
                }
                float f8 = od5Var.c;
                if (!sf5Var.z4.k()) {
                    xf5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof zf5) {
                        zf5 zf5Var2 = (zf5) view2;
                        x = (bf5Var.getX() + zf5Var2.getLeft()) - od5Var.getLeft();
                        y = (bf5Var.getY() + zf5Var2.getTop()) - od5Var.getTop();
                        x2 = kd5Var.getX() + xf5Var.getLeft();
                        y2 = kd5Var.getY() + xf5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((bf5Var.getX() + r6.getLeft()) - od5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((bf5Var.getY() + r6.getTop()) - od5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = kd5Var.getX() + xf5Var.getLeft() + (xf5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = kd5Var.getY() + xf5Var.getTop() + (xf5Var.getMeasuredHeight() >> 1);
                        ((hi5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    xf5Var.setTranslationX((x - x2) * f9);
                    xf5Var.setTranslationY((y - y2) * f9);
                    xf5Var.setScaleX(1.0f);
                    xf5Var.setScaleY(1.0f);
                    xf5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    xf5Var.setScaleX(1.0f);
                    xf5Var.setScaleY(1.0f);
                    xf5Var.setTranslationX(0.0f);
                    xf5Var.setTranslationY(0.0f);
                    xf5Var.setProgressToFullscreen(1.0f);
                    if (xf5Var.getRenderer() == null) {
                        xf5Var.setAlpha(f8);
                    }
                }
                i4++;
                hashMap2 = hashMap;
                f = 1.0f;
            }
        } else {
            z = true;
        }
        int i5 = 0;
        while (i5 < arrayList2.size()) {
            tg5 tg5Var = (tg5) arrayList2.get(i5);
            ag9 ag9Var = sf5Var.b4;
            pg5 pg5Var = tg5Var.a;
            if (!tg5Var.h && !tg5Var.f && !tg5Var.P) {
                tg5Var.y0 = false;
                float f10 = od5Var.c;
                if (tg5Var.r || tg5Var.b) {
                    arrayList = arrayList2;
                    zf5 zf5Var3 = tg5Var.c;
                    if (zf5Var3 == null && tg5Var.e == null) {
                        tg5Var.setTranslationX(0.0f);
                        tg5Var.setTranslationY(0.0f);
                    } else {
                        zf5 zf5Var4 = tg5Var.e;
                        if (zf5Var4 != null) {
                            zf5Var3 = zf5Var4;
                        } else {
                            ag9Var = bf5Var;
                        }
                        float x3 = ((ag9Var.getX() + zf5Var3.getX()) - tg5Var.getLeft()) - od5Var.getLeft();
                        float y3 = ((ag9Var.getY() + (zf5Var3.getY() + bm.M(2.0f))) - tg5Var.getTop()) - od5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        tg5Var.setTranslationX((x3 * f11) + f12);
                        tg5Var.setTranslationY((y3 * f11) + f12);
                    }
                    pg5Var.setRoundCorners(bm.M(8.0f));
                    xf5 xf5Var2 = tg5Var.d;
                    if (xf5Var2 != null) {
                        xf5Var2.setAlpha(f10);
                    }
                    if (!tg5Var.b && tg5Var.c == null && tg5Var.e == null) {
                        tg5Var.setAlpha(f10);
                    } else if (!tg5Var.F) {
                        tg5Var.setAlpha(1.0f);
                    }
                } else {
                    xf5 xf5Var3 = tg5Var.d;
                    if (xf5Var3 != null) {
                        kd5Var.getClass();
                        if (RecyclerView.T(xf5Var3) == -1 ? z : false) {
                            tg5Var.setAlpha(tg5Var.d.getAlpha());
                        } else if (tg5Var.c == null) {
                            if (tg5Var.w && !tg5Var.F) {
                                tg5Var.setAlpha(f10);
                            }
                            tg5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            tg5Var.d.setAlpha(1.0f);
                            if (tg5Var.w && !tg5Var.F) {
                                tg5Var.setAlpha(1.0f);
                            }
                        }
                        tg5Var.setTranslationX((kd5Var.getX() + tg5Var.d.getX()) - tg5Var.getLeft());
                        float f13 = 1.0f - f10;
                        tg5Var.setTranslationY((kd5Var.getY() + (tg5Var.d.getY() + (bm.M(2.0f) * f13))) - tg5Var.getTop());
                        pg5Var.setRoundCorners((bm.M(8.0f) * f13) + (bm.M(13.0f) * f10));
                    } else {
                        zf5 zf5Var5 = tg5Var.c;
                        if (zf5Var5 != null || tg5Var.e != null) {
                            zf5 zf5Var6 = tg5Var.e;
                            if (zf5Var6 == null) {
                                ag9Var = bf5Var;
                            } else if (zf5Var5 != null) {
                                arrayList = arrayList2;
                                if (!sf5.r5 || tg5Var.y.b) {
                                    ag9Var = bf5Var;
                                } else {
                                    zf5Var5 = zf5Var6;
                                }
                                tg5Var.setTranslationX(((ag9Var.getX() + zf5Var5.getX()) - tg5Var.getLeft()) - od5Var.getLeft());
                                tg5Var.setTranslationY(((ag9Var.getY() + (zf5Var5.getY() + bm.M(2.0f))) - tg5Var.getTop()) - od5Var.getTop());
                                pg5Var.setRoundCorners(bm.M(8.0f));
                                if (tg5Var.w && !tg5Var.F) {
                                    if (sf5.r5) {
                                        tg5Var.y0 = z;
                                        tg5Var.setAlpha(zf5Var5.getAlpha() * (1.0f - f10));
                                    } else if (tg5Var.c != null && tg5Var.e == null) {
                                        tg5Var.setAlpha(zf5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                zf5Var5 = zf5Var6;
                            }
                            arrayList = arrayList2;
                            tg5Var.setTranslationX(((ag9Var.getX() + zf5Var5.getX()) - tg5Var.getLeft()) - od5Var.getLeft());
                            tg5Var.setTranslationY(((ag9Var.getY() + (zf5Var5.getY() + bm.M(2.0f))) - tg5Var.getTop()) - od5Var.getTop());
                            pg5Var.setRoundCorners(bm.M(8.0f));
                            if (tg5Var.w) {
                                if (sf5.r5) {
                                }
                            }
                        }
                    }
                }
                i5++;
                arrayList2 = arrayList;
                z = true;
            }
            arrayList = arrayList2;
            i5++;
            arrayList2 = arrayList;
            z = true;
        }
        boolean z4 = sf5.r5;
        View view3 = sf5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - od5Var.c);
            view.setAlpha(1.0f - od5Var.c);
        }
        if (od5Var.M0) {
            bf5Var.setAlpha(f2 - od5Var.c);
        } else {
            bf5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (sf5Var.r4) {
            return;
        }
        boolean z5 = sf5Var.U3;
        hi5 hi5Var4 = sf5Var.I4;
        RectF rectF = this.V;
        if (!z5) {
            if (hi5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), sf5Var.H4);
                float y4 = bf5Var.getY();
                bf5Var.getY();
                bf5Var.getMeasuredHeight();
                if (!sf5Var.M4) {
                    if (sf5Var.L4 == null) {
                        tg5 tg5Var2 = sf5Var.K4;
                        if (tg5Var2 == null || !tg5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(od5Var.getX() + sf5Var.K4.getX(), od5Var.getY() + sf5Var.K4.getY());
                        sf5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(od5Var.getX() + kd5Var.getX() + sf5Var.L4.getX(), od5Var.getY() + kd5Var.getY() + sf5Var.L4.getY());
                    if (sf5Var.L4.getRenderer() == null || !sf5Var.L4.getRenderer().w || sf5Var.L4.getRenderer().b) {
                        sf5Var.L4.draw(canvas);
                    } else {
                        sf5Var.L4.getRenderer().draw(canvas);
                    }
                    sf5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = bf5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = bf5Var.getChildAt(i6);
                    if (childAt3 == sf5Var.I4) {
                        float max = Math.max(bf5Var.getLeft(), childAt3.getX() + bf5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + bf5Var.getY());
                        float min = Math.min(bf5Var.getRight(), childAt3.getX() + bf5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(bf5Var.getY() + bf5Var.getMeasuredHeight(), childAt3.getY() + bf5Var.getY() + sf5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + bf5Var.getLeft(), childAt3.getY() + bf5Var.getY());
                            float alpha = sf5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((sf5Var.I4.getClipHeight() - sf5Var.I4.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - alpha))) + sf5Var.I4.getMeasuredHeight()));
                            hi5 hi5Var5 = sf5Var.I4;
                            paint.getColor();
                            sva[] svaVarArr = hi5Var5.d;
                            if (TextUtils.isEmpty(svaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            svaVarArr[4].setFullAlpha(alpha);
                            svaVarArr[4].h(0, 0);
                            hi5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (hi5Var4 != null) {
            if (sf5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), sf5Var.H4);
            }
            float y5 = bf5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = bf5Var.getChildCount();
            float y6 = bf5Var.getY() + bf5Var.getMeasuredHeight();
            if (sf5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        hi5Var = null;
                        break;
                    }
                    View childAt4 = bf5Var.getChildAt(i7);
                    hi5Var = sf5Var.I4;
                    if (childAt4 == hi5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                hi5Var = sf5Var.I4;
            }
            if (hi5Var != null && y5 < y6) {
                canvas3.save();
                if (sf5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - sf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * sf5Var.S3) + ((1.0f - sf5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (sf5Var.M4) {
                    measuredWidth = ((sd5Var.getMeasuredWidth() + sd5Var.getTop()) * sf5Var.S3) + ((1.0f - sf5Var.S3) * (hi5Var.getY() + bf5Var.getY()));
                    left = (sd5Var.getLeft() * sf5Var.S3) + ((1.0f - sf5Var.S3) * (hi5Var.getX() + bf5Var.getLeft()));
                } else {
                    measuredWidth = sd5Var.getMeasuredWidth() + sd5Var.getTop();
                    left = sd5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (sf5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    hi5Var2 = hi5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    hi5Var2 = hi5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, hi5Var.getMeasuredWidth(), hi5Var.getClipHeight(), (int) (sf5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((hi5Var2.getClipHeight() - hi5Var2.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - sf5Var.S3))) + hi5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, hi5Var2.getMeasuredWidth(), clipHeight);
                hi5 hi5Var6 = hi5Var2;
                hi5Var6.setProgressToAvatarPreview(sf5Var.M4 ? sf5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - sf5Var.S3) * bm.M(13.0f);
                    fArr[i8 + 4] = bm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                hi5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (sf5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - sf5Var.T3.getMeasuredWidth()) - bm.M(14.0f);
                    if (sf5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, sf5Var.T3.getMeasuredWidth() + measuredWidth2, sf5Var.T3.getMeasuredHeight() + f15, (int) (sf5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    sf5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    sf5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (sf5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (sf5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    sf5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (sf5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (sf5Var.M4 && sf5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - sf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * sf5Var.S3) + ((1.0f - sf5Var.S3) * y6));
            }
            canvas3.scale(sd5Var.getScaleX(), sd5Var.getScaleY(), sd5Var.getX(), sd5Var.getY());
            canvas3.translate(sd5Var.getX(), sd5Var.getY());
            sd5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sf5 sf5Var = this.e0;
        bd5 bd5Var = sf5Var.k1;
        kd5 kd5Var = sf5Var.a4;
        bf5 bf5Var = sf5Var.F1;
        od5 od5Var = sf5Var.P3;
        if (sf5Var.g4) {
            if (view == bf5Var) {
                int childCount = bf5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bf5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == od5Var || view == bd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (sf5.r5 || od5Var.c != 1.0f || (view != sf5Var.D1 && view != sf5Var.V1 && view != sf5Var.C1 && view != sf5Var.T2 && view != sf5Var.q3)) {
            if (sf5Var.r4 && view == od5Var) {
                canvas.save();
                canvas.translate(kd5Var.getX() + od5Var.getX(), kd5Var.getY() + od5Var.getY());
                kd5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != sf5Var.o4 && view != sf5Var.T3 && view != sf5Var.I4 && (!sf5Var.Z3 || !sf5Var.V3 || (view != bf5Var && view != bd5Var && view != sf5Var.R1 && view != sf5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.I();
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = bm.M(74.0f);
        sf5 sf5Var = this.e0;
        ImageReceiver imageReceiver = sf5Var.O1;
        Drawable drawable = sf5Var.U1;
        od5 od5Var = sf5Var.P3;
        float f2 = sf5Var.o2 - M;
        int M2 = bm.M(15.0f) + getMeasuredHeight();
        int i = sf5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - sf5Var.r0) / ((M - sf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        sf5Var.J1();
        if (od5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                vxb.q0.setColor(sf5Var.K3);
                float f3 = sf5Var.s0;
                float f4 = sf5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - sf5Var.s0;
                float M3 = sf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, vxb.q0);
            }
            vxb.q0.setColor(Color.argb((int) (sf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(sf5Var.K3) * 0.8f), (int) (Color.green(sf5Var.K3) * 0.8f), (int) (Color.blue(sf5Var.K3) * 0.8f)));
            canvas.drawRect(sf5Var.s0, 0.0f, getMeasuredWidth() - sf5Var.s0, (int) (sf5Var.f0 * 1.0f), vxb.q0);
            ke5 ke5Var = sf5Var.p2;
            if (ke5Var != null) {
                vxb.q0.setColor(ke5Var.getBackgroundColor());
                canvas.drawRect(sf5Var.s0, 0.0f, getMeasuredWidth() - sf5Var.s0, (int) (sf5Var.f0 * 1.0f), vxb.q0);
            }
        }
        if (od5Var.c != 0.0f) {
            vxb.q0.setColor(hp2.o(vxb.v0(null, vxb.Pg, false), (int) (od5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vxb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        sf5 sf5Var = this.e0;
        sd5 sd5Var = sf5Var.o4;
        if (sf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = sf5Var.T3.getX();
            float y2 = sf5Var.T3.getY();
            float x3 = sf5Var.T3.getX() + sf5Var.T3.getMeasuredWidth();
            float y3 = sf5Var.T3.getY() + sf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(sd5Var.getX(), sd5Var.getY(), sd5Var.getX() + sd5Var.getMeasuredWidth(), sd5Var.getY() + sd5Var.getMeasuredWidth() + sf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                sf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || sf5Var.o2 == 0.0f || motionEvent.getY() >= sf5Var.o2 - bm.M(37.0f) || sf5Var.D1.getAlpha() != 0.0f || sf5Var.U3 || sf5Var.p2 != null || sf5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        sf5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        sf5 sf5Var = this.e0;
        if (sf5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        sf5Var.O0(true);
        return true;
    }

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        sf5 sf5Var = this.e0;
        View view = sf5Var.w4;
        View view2 = sf5Var.v4;
        bd5 bd5Var = sf5Var.k1;
        od5 od5Var = sf5Var.P3;
        bf5 bf5Var = sf5Var.F1;
        if (sf5.r5 && this.b0 != sf5Var.u4 && this.c0) {
            f = bf5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = sf5Var.u4;
        od5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        od5Var.s = false;
        sf5Var.A1();
        this.c0 = true;
        if (!z2 || bf5Var.getLeft() == f) {
            return;
        }
        float left = f - bf5Var.getLeft();
        bf5Var.setTranslationX(left);
        bd5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = bf5Var.animate().translationX(0.0f).setDuration(350L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        bd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        sf5 sf5Var = this.e0;
        ae5 ae5Var = sf5Var.v1;
        hd5 hd5Var = sf5Var.C1;
        LinearLayout linearLayout = sf5Var.q3;
        me5 me5Var = sf5Var.D1;
        ai5 ai5Var = sf5Var.c4;
        yf5 yf5Var = sf5Var.d4;
        ph4 ph4Var = sf5Var.N1;
        lwc lwcVar = sf5Var.r1;
        sva svaVar = sf5Var.J1;
        View view = sf5Var.V1;
        View view2 = sf5Var.w4;
        View view3 = sf5Var.v4;
        ArrayList arrayList = sf5Var.N3;
        sva svaVar2 = sf5Var.L1;
        yd5 yd5Var = sf5Var.w1;
        ArrayList arrayList2 = sf5Var.O3;
        ag9 ag9Var = sf5Var.b4;
        od5 od5Var = sf5Var.P3;
        bf5 bf5Var = sf5Var.F1;
        kd5 kd5Var = sf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !bm.R1();
        LaunchActivity launchActivity = sf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z2 = sf5.q5;
        }
        View.MeasureSpec.getSize(i);
        od5Var.getClass();
        boolean z3 = bm.R1() && View.MeasureSpec.getSize(i) > size && !sf5Var.d1();
        if (sf5.q5 != z2) {
            sf5.q5 = z2;
            if (lwcVar.getMeasuredWidth() == 0) {
                int i4 = lwcVar.getLayoutParams().width;
            }
            sf5Var.V = false;
            ph4Var.x1(sf5.q5 ? 6 : 2);
            bf5Var.d0();
            kd5Var.d0();
            this.a0 = true;
            TextView textView = sf5Var.H1;
            if (textView != null) {
                textView.setVisibility(!sf5.q5 ? 0 : 8);
            }
        }
        if (sf5.r5 != z3) {
            sf5.r5 = z3;
            ag9Var.setVisibility(z3 ? 0 : 8);
            bf5Var.d0();
            kd5Var.d0();
            z = true;
            this.a0 = true;
        } else {
            z = true;
        }
        if (this.a0) {
            sf5Var.y0(z);
            sf5Var.E1.f();
            yf5Var.G(ag9Var, false);
            if (sf5.r5) {
                ai5Var.I(ag9Var, false);
            }
            ag9Var.setVisibility(sf5.r5 ? 0 : 8);
            ai5Var.H(ag9Var, sf5.r5 && !od5Var.b, true);
            boolean z4 = sf5.r5;
            sf5Var.B4 = !z4 || od5Var.b;
            boolean z5 = !z4 && od5Var.b;
            yf5Var.F(kd5Var, z5);
            kd5Var.setVisibility(z5 ? 0 : 8);
            bf5Var.setVisibility((sf5.r5 || !od5Var.b) ? 0 : 8);
            ph4Var.x1(sf5.q5 ? 6 : 2);
            sf5Var.G1(false, false);
            bf5Var.d0();
            kd5Var.d0();
            bm.Y3(bf5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            od5Var.setIsTablet(sf5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((tg5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (sf5Var.d1() ? bm.M(72.0f) : bm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od5Var.getLayoutParams();
        if (sf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sf5Var.Y1[i6].getLayoutParams();
            if (sf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (ag9Var != null) {
            ((FrameLayout.LayoutParams) ag9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (yd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yd5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = bm.M(sf5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bf5Var.getLayoutParams();
        if (sf5.r5) {
            layoutParams3.gravity = sf5Var.u4 ? 5 : 1;
            layoutParams3.width = bm.M(320.0f);
            int M3 = bm.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = bm.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (sf5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = bm.M(14.0f);
                layoutParams3.rightMargin = bm.M(90.0f);
                layoutParams3.leftMargin = bm.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = bm.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = bm.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = bm.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!sf5.q5 || sf5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (sf5.r5) {
                layoutParams4.gravity = sf5Var.u4 ? 85 : 81;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (sf5.r5) {
                layoutParams5.gravity = sf5Var.u4 ? 85 : 81;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (sf5.q5) {
            kd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            kd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) sf5Var.k1.getLayoutParams();
        if (sf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = sf5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (sf5.q5) {
            layoutParams6.width = bm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!sf5.q5 || sf5.r5) {
            ((FrameLayout.LayoutParams) me5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) hd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) me5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) hd5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) kd5Var.getLayoutParams();
        if (sf5.q5) {
            if (!((lb6) kd5Var.getLayoutManager()).o) {
                ((lb6) kd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((lb6) kd5Var.getLayoutManager()).o) {
                ((lb6) kd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ae5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ae5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (yd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yd5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (paddingTop / 5) * 3);
        if (sf5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = a37.e(8.0f, paddingTop - max, 0);
        }
        if (bf5Var.getPaddingTop() != e || bf5Var.getPaddingBottom() != M) {
            bf5Var.setPadding(i3, e, i3, M);
        }
        if (svaVar2 != null) {
            int M5 = ((bm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) svaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) svaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) sf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    svaVar.setVisibility(0);
                    svaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            svaVar.setVisibility(4);
            svaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - bm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((tg5) arrayList.get(i7)).g(od5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            sf5Var.O0(false);
        }
        sf5Var.f4.f = getMeasuredWidth();
        sf5Var.J0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.e0.J1();
    }
}
