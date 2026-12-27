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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wk5 extends b6b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ pl5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = pl5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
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
        do5 do5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        do5 do5Var2;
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
        pl5 pl5Var = this.h0;
        View view = pl5Var.z4;
        ArrayList arrayList2 = pl5Var.Q3;
        jm5 jm5Var = pl5Var.U1;
        Paint paint = pl5Var.v2;
        gj5 gj5Var = pl5Var.d4;
        oj5 oj5Var = pl5Var.r4;
        kj5 kj5Var = pl5Var.S3;
        yk5 yk5Var = pl5Var.I1;
        boolean z3 = true;
        if (pl5Var.j4 || pl5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || an.n0) {
            f = 1.0f;
        } else {
            if (pl5Var.F4 == null) {
                pl5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = pxa.o();
                if (o == 1) {
                    M = an.M(12.0f);
                } else if (o != 2) {
                    M = an.M(15.0f);
                } else {
                    f4 = an.p;
                    pl5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = pxa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = pl5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    jm5Var.setBlurRoot(this);
                    RenderNode renderNode2 = pl5Var.F4;
                    float f6 = pl5Var.G4;
                    jm5Var.Y0 = renderNode2;
                    jm5Var.Z0 = f6;
                    xl6 xl6Var = pl5Var.j3;
                    xl6Var.d = this;
                    xl6Var.b = renderNode2;
                    xl6Var.c = f6;
                }
                f4 = M;
                pl5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = pxa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = pl5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                jm5Var.setBlurRoot(this);
                RenderNode renderNode22 = pl5Var.F4;
                float f62 = pl5Var.G4;
                jm5Var.Y0 = renderNode22;
                jm5Var.Z0 = f62;
                xl6 xl6Var2 = pl5Var.j3;
                xl6Var2.d = this;
                xl6Var2.b = renderNode22;
                xl6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / pl5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / pl5Var.G4);
            pl5Var.j4 = true;
            pl5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = pl5Var.F4.beginRecording();
            float f7 = f / pl5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            pl5Var.F4.endRecording();
            pl5Var.j4 = false;
        }
        for (int i = 0; i < yk5Var.getChildCount(); i++) {
            View childAt = yk5Var.getChildAt(i);
            if (childAt instanceof do5) {
                ((do5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof wl5)) {
                if (childAt.getMeasuredWidth() != yk5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((yk5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (kj5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < gj5Var.getChildCount(); i2++) {
                ((ul5) gj5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (gj5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < yk5Var.getChildCount()) {
                View childAt2 = yk5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof wl5) {
                        yk5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            wl5 wl5Var = (wl5) childAt2;
                            z2 = z3;
                            if (wl5Var.getRenderer() != kj5Var.H) {
                                hashMap2.put(wl5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof do5) {
                        yk5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            do5 do5Var3 = (do5) childAt2;
                            hashMap2.put(do5Var3.getParticipant(), do5Var3);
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
            while (i4 < gj5Var.getChildCount()) {
                ul5 ul5Var = (ul5) gj5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(ul5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(ul5Var.getParticipant());
                }
                float f8 = kj5Var.c;
                if (!pl5Var.C4.k()) {
                    ul5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof wl5) {
                        wl5 wl5Var2 = (wl5) view2;
                        x = (yk5Var.getX() + wl5Var2.getLeft()) - kj5Var.getLeft();
                        y = (yk5Var.getY() + wl5Var2.getTop()) - kj5Var.getTop();
                        x2 = gj5Var.getX() + ul5Var.getLeft();
                        y2 = gj5Var.getY() + ul5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((yk5Var.getX() + r6.getLeft()) - kj5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((yk5Var.getY() + r6.getTop()) - kj5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = gj5Var.getX() + ul5Var.getLeft() + (ul5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = gj5Var.getY() + ul5Var.getTop() + (ul5Var.getMeasuredHeight() >> 1);
                        ((do5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    ul5Var.setTranslationX((x - x2) * f9);
                    ul5Var.setTranslationY((y - y2) * f9);
                    ul5Var.setScaleX(1.0f);
                    ul5Var.setScaleY(1.0f);
                    ul5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    ul5Var.setScaleX(1.0f);
                    ul5Var.setScaleY(1.0f);
                    ul5Var.setTranslationX(0.0f);
                    ul5Var.setTranslationY(0.0f);
                    ul5Var.setProgressToFullscreen(1.0f);
                    if (ul5Var.getRenderer() == null) {
                        ul5Var.setAlpha(f8);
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
            pm5 pm5Var = (pm5) arrayList2.get(i5);
            oo9 oo9Var = pl5Var.e4;
            lm5 lm5Var = pm5Var.a;
            if (!pm5Var.h && !pm5Var.f && !pm5Var.S) {
                pm5Var.B0 = false;
                float f10 = kj5Var.c;
                if (pm5Var.r || pm5Var.b) {
                    arrayList = arrayList2;
                    wl5 wl5Var3 = pm5Var.c;
                    if (wl5Var3 == null && pm5Var.e == null) {
                        pm5Var.setTranslationX(0.0f);
                        pm5Var.setTranslationY(0.0f);
                    } else {
                        wl5 wl5Var4 = pm5Var.e;
                        if (wl5Var4 != null) {
                            wl5Var3 = wl5Var4;
                        } else {
                            oo9Var = yk5Var;
                        }
                        float x3 = ((oo9Var.getX() + wl5Var3.getX()) - pm5Var.getLeft()) - kj5Var.getLeft();
                        float y3 = ((oo9Var.getY() + (wl5Var3.getY() + an.M(2.0f))) - pm5Var.getTop()) - kj5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        pm5Var.setTranslationX((x3 * f11) + f12);
                        pm5Var.setTranslationY((y3 * f11) + f12);
                    }
                    lm5Var.setRoundCorners(an.M(8.0f));
                    ul5 ul5Var2 = pm5Var.d;
                    if (ul5Var2 != null) {
                        ul5Var2.setAlpha(f10);
                    }
                    if (!pm5Var.b && pm5Var.c == null && pm5Var.e == null) {
                        pm5Var.setAlpha(f10);
                    } else if (!pm5Var.I) {
                        pm5Var.setAlpha(1.0f);
                    }
                } else {
                    ul5 ul5Var3 = pm5Var.d;
                    if (ul5Var3 != null) {
                        gj5Var.getClass();
                        if (RecyclerView.U(ul5Var3) == -1 ? z : false) {
                            pm5Var.setAlpha(pm5Var.d.getAlpha());
                        } else if (pm5Var.c == null) {
                            if (pm5Var.w && !pm5Var.I) {
                                pm5Var.setAlpha(f10);
                            }
                            pm5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            pm5Var.d.setAlpha(1.0f);
                            if (pm5Var.w && !pm5Var.I) {
                                pm5Var.setAlpha(1.0f);
                            }
                        }
                        pm5Var.setTranslationX((gj5Var.getX() + pm5Var.d.getX()) - pm5Var.getLeft());
                        float f13 = 1.0f - f10;
                        pm5Var.setTranslationY((gj5Var.getY() + (pm5Var.d.getY() + (an.M(2.0f) * f13))) - pm5Var.getTop());
                        lm5Var.setRoundCorners((an.M(8.0f) * f13) + (an.M(13.0f) * f10));
                    } else {
                        wl5 wl5Var5 = pm5Var.c;
                        if (wl5Var5 != null || pm5Var.e != null) {
                            wl5 wl5Var6 = pm5Var.e;
                            if (wl5Var6 == null) {
                                oo9Var = yk5Var;
                            } else if (wl5Var5 != null) {
                                arrayList = arrayList2;
                                if (!pl5.u5 || pm5Var.y.b) {
                                    oo9Var = yk5Var;
                                } else {
                                    wl5Var5 = wl5Var6;
                                }
                                pm5Var.setTranslationX(((oo9Var.getX() + wl5Var5.getX()) - pm5Var.getLeft()) - kj5Var.getLeft());
                                pm5Var.setTranslationY(((oo9Var.getY() + (wl5Var5.getY() + an.M(2.0f))) - pm5Var.getTop()) - kj5Var.getTop());
                                lm5Var.setRoundCorners(an.M(8.0f));
                                if (pm5Var.w && !pm5Var.I) {
                                    if (pl5.u5) {
                                        pm5Var.B0 = z;
                                        pm5Var.setAlpha(wl5Var5.getAlpha() * (1.0f - f10));
                                    } else if (pm5Var.c != null && pm5Var.e == null) {
                                        pm5Var.setAlpha(wl5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                wl5Var5 = wl5Var6;
                            }
                            arrayList = arrayList2;
                            pm5Var.setTranslationX(((oo9Var.getX() + wl5Var5.getX()) - pm5Var.getLeft()) - kj5Var.getLeft());
                            pm5Var.setTranslationY(((oo9Var.getY() + (wl5Var5.getY() + an.M(2.0f))) - pm5Var.getTop()) - kj5Var.getTop());
                            lm5Var.setRoundCorners(an.M(8.0f));
                            if (pm5Var.w) {
                                if (pl5.u5) {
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
        boolean z4 = pl5.u5;
        View view3 = pl5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - kj5Var.c);
            view.setAlpha(1.0f - kj5Var.c);
        }
        if (kj5Var.P0) {
            yk5Var.setAlpha(f2 - kj5Var.c);
        } else {
            yk5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (pl5Var.u4) {
            return;
        }
        boolean z5 = pl5Var.X3;
        do5 do5Var4 = pl5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (do5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), pl5Var.K4);
                float y4 = yk5Var.getY();
                yk5Var.getY();
                yk5Var.getMeasuredHeight();
                if (!pl5Var.P4) {
                    if (pl5Var.O4 == null) {
                        pm5 pm5Var2 = pl5Var.N4;
                        if (pm5Var2 == null || !pm5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(kj5Var.getX() + pl5Var.N4.getX(), kj5Var.getY() + pl5Var.N4.getY());
                        pl5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(kj5Var.getX() + gj5Var.getX() + pl5Var.O4.getX(), kj5Var.getY() + gj5Var.getY() + pl5Var.O4.getY());
                    if (pl5Var.O4.getRenderer() == null || !pl5Var.O4.getRenderer().w || pl5Var.O4.getRenderer().b) {
                        pl5Var.O4.draw(canvas);
                    } else {
                        pl5Var.O4.getRenderer().draw(canvas);
                    }
                    pl5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = yk5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = yk5Var.getChildAt(i6);
                    if (childAt3 == pl5Var.L4) {
                        float max = Math.max(yk5Var.getLeft(), childAt3.getX() + yk5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + yk5Var.getY());
                        float min = Math.min(yk5Var.getRight(), childAt3.getX() + yk5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(yk5Var.getY() + yk5Var.getMeasuredHeight(), childAt3.getY() + yk5Var.getY() + pl5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + yk5Var.getLeft(), childAt3.getY() + yk5Var.getY());
                            float alpha = pl5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((pl5Var.L4.getClipHeight() - pl5Var.L4.getMeasuredHeight()) * (1.0f - d93.g.getInterpolation(1.0f - alpha))) + pl5Var.L4.getMeasuredHeight()));
                            do5 do5Var5 = pl5Var.L4;
                            paint.getColor();
                            i5b[] i5bVarArr = do5Var5.d;
                            if (TextUtils.isEmpty(i5bVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            i5bVarArr[4].setFullAlpha(alpha);
                            i5bVarArr[4].h(0, 0);
                            do5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (do5Var4 != null) {
            if (pl5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), pl5Var.K4);
            }
            float y5 = yk5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = yk5Var.getChildCount();
            float y6 = yk5Var.getY() + yk5Var.getMeasuredHeight();
            if (pl5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        do5Var = null;
                        break;
                    }
                    View childAt4 = yk5Var.getChildAt(i7);
                    do5Var = pl5Var.L4;
                    if (childAt4 == do5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                do5Var = pl5Var.L4;
            }
            if (do5Var != null && y5 < y6) {
                canvas3.save();
                if (pl5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - pl5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * pl5Var.V3) + ((1.0f - pl5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (pl5Var.P4) {
                    measuredWidth = ((oj5Var.getMeasuredWidth() + oj5Var.getTop()) * pl5Var.V3) + ((1.0f - pl5Var.V3) * (do5Var.getY() + yk5Var.getY()));
                    left = (oj5Var.getLeft() * pl5Var.V3) + ((1.0f - pl5Var.V3) * (do5Var.getX() + yk5Var.getLeft()));
                } else {
                    measuredWidth = oj5Var.getMeasuredWidth() + oj5Var.getTop();
                    left = oj5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (pl5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    do5Var2 = do5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    do5Var2 = do5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, do5Var.getMeasuredWidth(), do5Var.getClipHeight(), (int) (pl5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((do5Var2.getClipHeight() - do5Var2.getMeasuredHeight()) * (1.0f - d93.g.getInterpolation(1.0f - pl5Var.V3))) + do5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, do5Var2.getMeasuredWidth(), clipHeight);
                do5 do5Var6 = do5Var2;
                do5Var6.setProgressToAvatarPreview(pl5Var.P4 ? pl5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - pl5Var.V3) * an.M(13.0f);
                    fArr[i8 + 4] = an.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                do5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (pl5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - pl5Var.W3.getMeasuredWidth()) - an.M(14.0f);
                    if (pl5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, pl5Var.W3.getMeasuredWidth() + measuredWidth2, pl5Var.W3.getMeasuredHeight() + f15, (int) (pl5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    pl5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    pl5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (pl5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (pl5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    pl5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (pl5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (pl5Var.P4 && pl5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - pl5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * pl5Var.V3) + ((1.0f - pl5Var.V3) * y6));
            }
            canvas3.scale(oj5Var.getScaleX(), oj5Var.getScaleY(), oj5Var.getX(), oj5Var.getY());
            canvas3.translate(oj5Var.getX(), oj5Var.getY());
            oj5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pl5 pl5Var = this.h0;
        xi5 xi5Var = pl5Var.n1;
        gj5 gj5Var = pl5Var.d4;
        yk5 yk5Var = pl5Var.I1;
        kj5 kj5Var = pl5Var.S3;
        if (pl5Var.j4) {
            if (view == yk5Var) {
                int childCount = yk5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = yk5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == kj5Var || view == xi5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (pl5.u5 || kj5Var.c != 1.0f || (view != pl5Var.G1 && view != pl5Var.Y1 && view != pl5Var.F1 && view != pl5Var.W2 && view != pl5Var.t3)) {
            if (pl5Var.u4 && view == kj5Var) {
                canvas.save();
                canvas.translate(gj5Var.getX() + kj5Var.getX(), gj5Var.getY() + kj5Var.getY());
                gj5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != pl5Var.r4 && view != pl5Var.W3 && view != pl5Var.L4 && (!pl5Var.c4 || !pl5Var.Y3 || (view != yk5Var && view != xi5Var && view != pl5Var.U1 && view != pl5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = an.M(74.0f);
        pl5 pl5Var = this.h0;
        ImageReceiver imageReceiver = pl5Var.R1;
        Drawable drawable = pl5Var.X1;
        kj5 kj5Var = pl5Var.S3;
        float f2 = pl5Var.r2 - M;
        int M2 = an.M(15.0f) + getMeasuredHeight();
        int i = pl5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - pl5Var.u0) / ((M - pl5Var.u0) - an.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        pl5Var.K1();
        if (kj5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                ord.q0.setColor(pl5Var.N3);
                float f3 = pl5Var.v0;
                float f4 = pl5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - pl5Var.v0;
                float M3 = pl5Var.u0 + paddingTop + an.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
            }
            ord.q0.setColor(Color.argb((int) (pl5Var.G1.getAlpha() * 255.0f), (int) (Color.red(pl5Var.N3) * 0.8f), (int) (Color.green(pl5Var.N3) * 0.8f), (int) (Color.blue(pl5Var.N3) * 0.8f)));
            canvas.drawRect(pl5Var.v0, 0.0f, getMeasuredWidth() - pl5Var.v0, (int) (pl5Var.i0 * 1.0f), ord.q0);
            gk5 gk5Var = pl5Var.s2;
            if (gk5Var != null) {
                ord.q0.setColor(gk5Var.getBackgroundColor());
                canvas.drawRect(pl5Var.v0, 0.0f, getMeasuredWidth() - pl5Var.v0, (int) (pl5Var.i0 * 1.0f), ord.q0);
            }
        }
        if (kj5Var.c != 0.0f) {
            ord.q0.setColor(gr2.p(ord.v0(null, ord.Pg, false), (int) (kj5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ord.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - an.M(30.0f), (getMeasuredHeight() / 2.0f) - an.M(30.0f), an.M(60.0f), an.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pl5 pl5Var = this.h0;
        oj5 oj5Var = pl5Var.r4;
        if (pl5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = pl5Var.W3.getX();
            float y2 = pl5Var.W3.getY();
            float x3 = pl5Var.W3.getX() + pl5Var.W3.getMeasuredWidth();
            float y3 = pl5Var.W3.getY() + pl5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(oj5Var.getX(), oj5Var.getY(), oj5Var.getX() + oj5Var.getMeasuredWidth(), oj5Var.getY() + oj5Var.getMeasuredWidth() + pl5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                pl5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || pl5Var.r2 == 0.0f || motionEvent.getY() >= pl5Var.r2 - an.M(37.0f) || pl5Var.G1.getAlpha() != 0.0f || pl5Var.X3 || pl5Var.s2 != null || pl5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        pl5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        pl5 pl5Var = this.h0;
        if (pl5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        pl5Var.P0(true);
        return true;
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        pl5 pl5Var = this.h0;
        View view = pl5Var.z4;
        View view2 = pl5Var.y4;
        xi5 xi5Var = pl5Var.n1;
        kj5 kj5Var = pl5Var.S3;
        yk5 yk5Var = pl5Var.I1;
        if (pl5.u5 && this.e0 != pl5Var.x4 && this.f0) {
            f = yk5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = pl5Var.x4;
        kj5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        kj5Var.s = false;
        pl5Var.B1();
        this.f0 = true;
        if (!z2 || yk5Var.getLeft() == f) {
            return;
        }
        float left = f - yk5Var.getLeft();
        yk5Var.setTranslationX(left);
        xi5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = yk5Var.animate().translationX(0.0f).setDuration(350L);
        d93 d93Var = d93.f;
        duration.setInterpolator(d93Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(d93Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(d93Var).start();
        xi5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(d93Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int d;
        pl5 pl5Var = this.h0;
        wj5 wj5Var = pl5Var.y1;
        dj5 dj5Var = pl5Var.F1;
        LinearLayout linearLayout = pl5Var.t3;
        ik5 ik5Var = pl5Var.G1;
        wn5 wn5Var = pl5Var.f4;
        vl5 vl5Var = pl5Var.g4;
        em4 em4Var = pl5Var.Q1;
        ate ateVar = pl5Var.u1;
        i5b i5bVar = pl5Var.M1;
        View view = pl5Var.Y1;
        View view2 = pl5Var.z4;
        View view3 = pl5Var.y4;
        ArrayList arrayList = pl5Var.Q3;
        i5b i5bVar2 = pl5Var.O1;
        uj5 uj5Var = pl5Var.z1;
        ArrayList arrayList2 = pl5Var.R3;
        oo9 oo9Var = pl5Var.e4;
        kj5 kj5Var = pl5Var.S3;
        yk5 yk5Var = pl5Var.I1;
        gj5 gj5Var = pl5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !an.S1();
        LaunchActivity launchActivity = pl5Var.a2;
        if (launchActivity != null && an.J1(launchActivity)) {
            z2 = pl5.t5;
        }
        View.MeasureSpec.getSize(i);
        kj5Var.getClass();
        boolean z3 = an.S1() && View.MeasureSpec.getSize(i) > size && !pl5Var.e1();
        if (pl5.t5 != z2) {
            pl5.t5 = z2;
            if (ateVar.getMeasuredWidth() == 0) {
                int i4 = ateVar.getLayoutParams().width;
            }
            pl5Var.Y = false;
            em4Var.x1(pl5.t5 ? 6 : 2);
            yk5Var.e0();
            gj5Var.e0();
            this.d0 = true;
            TextView textView = pl5Var.K1;
            if (textView != null) {
                textView.setVisibility(!pl5.t5 ? 0 : 8);
            }
        }
        if (pl5.u5 != z3) {
            pl5.u5 = z3;
            oo9Var.setVisibility(z3 ? 0 : 8);
            yk5Var.e0();
            gj5Var.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            pl5Var.z0(z);
            pl5Var.H1.f();
            vl5Var.G(oo9Var, false);
            if (pl5.u5) {
                wn5Var.I(oo9Var, false);
            }
            oo9Var.setVisibility(pl5.u5 ? 0 : 8);
            wn5Var.H(oo9Var, pl5.u5 && !kj5Var.b, true);
            boolean z4 = pl5.u5;
            pl5Var.E4 = !z4 || kj5Var.b;
            boolean z5 = !z4 && kj5Var.b;
            vl5Var.F(gj5Var, z5);
            gj5Var.setVisibility(z5 ? 0 : 8);
            yk5Var.setVisibility((pl5.u5 || !kj5Var.b) ? 0 : 8);
            em4Var.x1(pl5.t5 ? 6 : 2);
            pl5Var.H1(false, false);
            yk5Var.e0();
            gj5Var.e0();
            an.a4(yk5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            kj5Var.setIsTablet(pl5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((pm5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (pl5Var.e1() ? an.M(72.0f) : an.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kj5Var.getLayoutParams();
        if (pl5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pl5Var.b2[i6].getLayoutParams();
            if (pl5.u5) {
                layoutParams2.rightMargin = an.M(328.0f);
            } else {
                layoutParams2.rightMargin = an.M(8.0f);
            }
        }
        if (oo9Var != null) {
            ((FrameLayout.LayoutParams) oo9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (uj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) uj5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = an.M(pl5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yk5Var.getLayoutParams();
        if (pl5.u5) {
            layoutParams3.gravity = pl5Var.x4 ? 5 : 1;
            layoutParams3.width = an.M(320.0f);
            int M3 = an.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = an.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (pl5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = an.M(14.0f);
                layoutParams3.rightMargin = an.M(90.0f);
                layoutParams3.leftMargin = an.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = an.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = an.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = an.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!pl5.t5 || pl5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (pl5.u5) {
                layoutParams4.gravity = pl5Var.x4 ? 85 : 81;
                layoutParams4.width = an.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (pl5.u5) {
                layoutParams5.gravity = pl5Var.x4 ? 85 : 81;
                layoutParams5.width = an.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (pl5.t5) {
            gj5Var.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
        } else {
            gj5Var.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) pl5Var.n1.getLayoutParams();
        if (pl5.u5) {
            layoutParams6.width = an.M(320.0f);
            layoutParams6.height = an.M(120.0f);
            layoutParams6.gravity = pl5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (pl5.t5) {
            layoutParams6.width = an.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = an.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!pl5.t5 || pl5.u5) {
            ((FrameLayout.LayoutParams) ik5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) dj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) ik5Var.getLayoutParams()).rightMargin = an.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = an.M(f);
            ((FrameLayout.LayoutParams) dj5Var.getLayoutParams()).rightMargin = an.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = an.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) gj5Var.getLayoutParams();
        if (pl5.t5) {
            if (!((xh6) gj5Var.getLayoutManager()).o) {
                ((xh6) gj5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = an.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = an.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((xh6) gj5Var.getLayoutManager()).o) {
                ((xh6) gj5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = an.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = an.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        wj5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) wj5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (uj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) uj5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(an.M(259.0f), (paddingTop / 5) * 3);
        if (pl5.u5) {
            d = 0;
            i3 = 0;
        } else {
            i3 = 0;
            d = qz6.d(8.0f, paddingTop - max, 0);
        }
        if (yk5Var.getPaddingTop() != d || yk5Var.getPaddingBottom() != M) {
            yk5Var.setPadding(i3, d, i3, M);
        }
        if (i5bVar2 != null) {
            int M5 = ((an.M(60.0f) + (paddingTop - d)) / 2) + d;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) i5bVar.getLayoutParams();
            layoutParams9.topMargin = M5 - an.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) i5bVar2.getLayoutParams();
            layoutParams10.topMargin = an.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) pl5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (an.M(20.0f) + layoutParams10.topMargin <= size - an.M(231.0f)) {
                    i5bVar.setVisibility(0);
                    i5bVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            i5bVar.setVisibility(4);
            i5bVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - an.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((pm5) arrayList.get(i7)).g(kj5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            pl5Var.P0(false);
        }
        pl5Var.i4.f = getMeasuredWidth();
        pl5Var.K0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.h0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.h0.K1();
    }
}
