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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xj5 extends l4b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ rk5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = rk5Var;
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
        fn5 fn5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        fn5 fn5Var2;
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
        rk5 rk5Var = this.h0;
        View view = rk5Var.z4;
        ArrayList arrayList2 = rk5Var.Q3;
        ll5 ll5Var = rk5Var.U1;
        Paint paint = rk5Var.v2;
        ii5 ii5Var = rk5Var.d4;
        qi5 qi5Var = rk5Var.r4;
        mi5 mi5Var = rk5Var.S3;
        zj5 zj5Var = rk5Var.I1;
        boolean z3 = true;
        if (rk5Var.j4 || rk5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || cm.n0) {
            f = 1.0f;
        } else {
            if (rk5Var.F4 == null) {
                rk5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = hwa.o();
                if (o == 1) {
                    M = cm.M(12.0f);
                } else if (o != 2) {
                    M = cm.M(15.0f);
                } else {
                    f4 = cm.p;
                    rk5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = hwa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = rk5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    ll5Var.setBlurRoot(this);
                    RenderNode renderNode2 = rk5Var.F4;
                    float f6 = rk5Var.G4;
                    ll5Var.Y0 = renderNode2;
                    ll5Var.Z0 = f6;
                    uk6 uk6Var = rk5Var.j3;
                    uk6Var.d = this;
                    uk6Var.b = renderNode2;
                    uk6Var.c = f6;
                }
                f4 = M;
                rk5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = hwa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = rk5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                ll5Var.setBlurRoot(this);
                RenderNode renderNode22 = rk5Var.F4;
                float f62 = rk5Var.G4;
                ll5Var.Y0 = renderNode22;
                ll5Var.Z0 = f62;
                uk6 uk6Var2 = rk5Var.j3;
                uk6Var2.d = this;
                uk6Var2.b = renderNode22;
                uk6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / rk5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / rk5Var.G4);
            rk5Var.j4 = true;
            rk5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = rk5Var.F4.beginRecording();
            float f7 = f / rk5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            rk5Var.F4.endRecording();
            rk5Var.j4 = false;
        }
        for (int i = 0; i < zj5Var.getChildCount(); i++) {
            View childAt = zj5Var.getChildAt(i);
            if (childAt instanceof fn5) {
                ((fn5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof yk5)) {
                if (childAt.getMeasuredWidth() != zj5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((zj5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (mi5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < ii5Var.getChildCount(); i2++) {
                ((wk5) ii5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (ii5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < zj5Var.getChildCount()) {
                View childAt2 = zj5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof yk5) {
                        zj5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            yk5 yk5Var = (yk5) childAt2;
                            z2 = z3;
                            if (yk5Var.getRenderer() != mi5Var.H) {
                                hashMap2.put(yk5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof fn5) {
                        zj5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            fn5 fn5Var3 = (fn5) childAt2;
                            hashMap2.put(fn5Var3.getParticipant(), fn5Var3);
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
            while (i4 < ii5Var.getChildCount()) {
                wk5 wk5Var = (wk5) ii5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(wk5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(wk5Var.getParticipant());
                }
                float f8 = mi5Var.c;
                if (!rk5Var.C4.k()) {
                    wk5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof yk5) {
                        yk5 yk5Var2 = (yk5) view2;
                        x = (zj5Var.getX() + yk5Var2.getLeft()) - mi5Var.getLeft();
                        y = (zj5Var.getY() + yk5Var2.getTop()) - mi5Var.getTop();
                        x2 = ii5Var.getX() + wk5Var.getLeft();
                        y2 = ii5Var.getY() + wk5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((zj5Var.getX() + r6.getLeft()) - mi5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((zj5Var.getY() + r6.getTop()) - mi5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = ii5Var.getX() + wk5Var.getLeft() + (wk5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = ii5Var.getY() + wk5Var.getTop() + (wk5Var.getMeasuredHeight() >> 1);
                        ((fn5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    wk5Var.setTranslationX((x - x2) * f9);
                    wk5Var.setTranslationY((y - y2) * f9);
                    wk5Var.setScaleX(1.0f);
                    wk5Var.setScaleY(1.0f);
                    wk5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    wk5Var.setScaleX(1.0f);
                    wk5Var.setScaleY(1.0f);
                    wk5Var.setTranslationX(0.0f);
                    wk5Var.setTranslationY(0.0f);
                    wk5Var.setProgressToFullscreen(1.0f);
                    if (wk5Var.getRenderer() == null) {
                        wk5Var.setAlpha(f8);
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
            rl5 rl5Var = (rl5) arrayList2.get(i5);
            bn9 bn9Var = rk5Var.e4;
            nl5 nl5Var = rl5Var.a;
            if (!rl5Var.h && !rl5Var.f && !rl5Var.S) {
                rl5Var.B0 = false;
                float f10 = mi5Var.c;
                if (rl5Var.r || rl5Var.b) {
                    arrayList = arrayList2;
                    yk5 yk5Var3 = rl5Var.c;
                    if (yk5Var3 == null && rl5Var.e == null) {
                        rl5Var.setTranslationX(0.0f);
                        rl5Var.setTranslationY(0.0f);
                    } else {
                        yk5 yk5Var4 = rl5Var.e;
                        if (yk5Var4 != null) {
                            yk5Var3 = yk5Var4;
                        } else {
                            bn9Var = zj5Var;
                        }
                        float x3 = ((bn9Var.getX() + yk5Var3.getX()) - rl5Var.getLeft()) - mi5Var.getLeft();
                        float y3 = ((bn9Var.getY() + (yk5Var3.getY() + cm.M(2.0f))) - rl5Var.getTop()) - mi5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        rl5Var.setTranslationX((x3 * f11) + f12);
                        rl5Var.setTranslationY((y3 * f11) + f12);
                    }
                    nl5Var.setRoundCorners(cm.M(8.0f));
                    wk5 wk5Var2 = rl5Var.d;
                    if (wk5Var2 != null) {
                        wk5Var2.setAlpha(f10);
                    }
                    if (!rl5Var.b && rl5Var.c == null && rl5Var.e == null) {
                        rl5Var.setAlpha(f10);
                    } else if (!rl5Var.I) {
                        rl5Var.setAlpha(1.0f);
                    }
                } else {
                    wk5 wk5Var3 = rl5Var.d;
                    if (wk5Var3 != null) {
                        ii5Var.getClass();
                        if (RecyclerView.U(wk5Var3) == -1 ? z : false) {
                            rl5Var.setAlpha(rl5Var.d.getAlpha());
                        } else if (rl5Var.c == null) {
                            if (rl5Var.w && !rl5Var.I) {
                                rl5Var.setAlpha(f10);
                            }
                            rl5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            rl5Var.d.setAlpha(1.0f);
                            if (rl5Var.w && !rl5Var.I) {
                                rl5Var.setAlpha(1.0f);
                            }
                        }
                        rl5Var.setTranslationX((ii5Var.getX() + rl5Var.d.getX()) - rl5Var.getLeft());
                        float f13 = 1.0f - f10;
                        rl5Var.setTranslationY((ii5Var.getY() + (rl5Var.d.getY() + (cm.M(2.0f) * f13))) - rl5Var.getTop());
                        nl5Var.setRoundCorners((cm.M(8.0f) * f13) + (cm.M(13.0f) * f10));
                    } else {
                        yk5 yk5Var5 = rl5Var.c;
                        if (yk5Var5 != null || rl5Var.e != null) {
                            yk5 yk5Var6 = rl5Var.e;
                            if (yk5Var6 == null) {
                                bn9Var = zj5Var;
                            } else if (yk5Var5 != null) {
                                arrayList = arrayList2;
                                if (!rk5.u5 || rl5Var.y.b) {
                                    bn9Var = zj5Var;
                                } else {
                                    yk5Var5 = yk5Var6;
                                }
                                rl5Var.setTranslationX(((bn9Var.getX() + yk5Var5.getX()) - rl5Var.getLeft()) - mi5Var.getLeft());
                                rl5Var.setTranslationY(((bn9Var.getY() + (yk5Var5.getY() + cm.M(2.0f))) - rl5Var.getTop()) - mi5Var.getTop());
                                nl5Var.setRoundCorners(cm.M(8.0f));
                                if (rl5Var.w && !rl5Var.I) {
                                    if (rk5.u5) {
                                        rl5Var.B0 = z;
                                        rl5Var.setAlpha(yk5Var5.getAlpha() * (1.0f - f10));
                                    } else if (rl5Var.c != null && rl5Var.e == null) {
                                        rl5Var.setAlpha(yk5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                yk5Var5 = yk5Var6;
                            }
                            arrayList = arrayList2;
                            rl5Var.setTranslationX(((bn9Var.getX() + yk5Var5.getX()) - rl5Var.getLeft()) - mi5Var.getLeft());
                            rl5Var.setTranslationY(((bn9Var.getY() + (yk5Var5.getY() + cm.M(2.0f))) - rl5Var.getTop()) - mi5Var.getTop());
                            nl5Var.setRoundCorners(cm.M(8.0f));
                            if (rl5Var.w) {
                                if (rk5.u5) {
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
        boolean z4 = rk5.u5;
        View view3 = rk5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - mi5Var.c);
            view.setAlpha(1.0f - mi5Var.c);
        }
        if (mi5Var.P0) {
            zj5Var.setAlpha(f2 - mi5Var.c);
        } else {
            zj5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (rk5Var.u4) {
            return;
        }
        boolean z5 = rk5Var.X3;
        fn5 fn5Var4 = rk5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (fn5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rk5Var.K4);
                float y4 = zj5Var.getY();
                zj5Var.getY();
                zj5Var.getMeasuredHeight();
                if (!rk5Var.P4) {
                    if (rk5Var.O4 == null) {
                        rl5 rl5Var2 = rk5Var.N4;
                        if (rl5Var2 == null || !rl5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(mi5Var.getX() + rk5Var.N4.getX(), mi5Var.getY() + rk5Var.N4.getY());
                        rk5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(mi5Var.getX() + ii5Var.getX() + rk5Var.O4.getX(), mi5Var.getY() + ii5Var.getY() + rk5Var.O4.getY());
                    if (rk5Var.O4.getRenderer() == null || !rk5Var.O4.getRenderer().w || rk5Var.O4.getRenderer().b) {
                        rk5Var.O4.draw(canvas);
                    } else {
                        rk5Var.O4.getRenderer().draw(canvas);
                    }
                    rk5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = zj5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = zj5Var.getChildAt(i6);
                    if (childAt3 == rk5Var.L4) {
                        float max = Math.max(zj5Var.getLeft(), childAt3.getX() + zj5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + zj5Var.getY());
                        float min = Math.min(zj5Var.getRight(), childAt3.getX() + zj5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(zj5Var.getY() + zj5Var.getMeasuredHeight(), childAt3.getY() + zj5Var.getY() + rk5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + zj5Var.getLeft(), childAt3.getY() + zj5Var.getY());
                            float alpha = rk5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((rk5Var.L4.getClipHeight() - rk5Var.L4.getMeasuredHeight()) * (1.0f - i83.g.getInterpolation(1.0f - alpha))) + rk5Var.L4.getMeasuredHeight()));
                            fn5 fn5Var5 = rk5Var.L4;
                            paint.getColor();
                            t3b[] t3bVarArr = fn5Var5.d;
                            if (TextUtils.isEmpty(t3bVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            t3bVarArr[4].setFullAlpha(alpha);
                            t3bVarArr[4].h(0, 0);
                            fn5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (fn5Var4 != null) {
            if (rk5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rk5Var.K4);
            }
            float y5 = zj5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = zj5Var.getChildCount();
            float y6 = zj5Var.getY() + zj5Var.getMeasuredHeight();
            if (rk5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        fn5Var = null;
                        break;
                    }
                    View childAt4 = zj5Var.getChildAt(i7);
                    fn5Var = rk5Var.L4;
                    if (childAt4 == fn5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                fn5Var = rk5Var.L4;
            }
            if (fn5Var != null && y5 < y6) {
                canvas3.save();
                if (rk5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - rk5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * rk5Var.V3) + ((1.0f - rk5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (rk5Var.P4) {
                    measuredWidth = ((qi5Var.getMeasuredWidth() + qi5Var.getTop()) * rk5Var.V3) + ((1.0f - rk5Var.V3) * (fn5Var.getY() + zj5Var.getY()));
                    left = (qi5Var.getLeft() * rk5Var.V3) + ((1.0f - rk5Var.V3) * (fn5Var.getX() + zj5Var.getLeft()));
                } else {
                    measuredWidth = qi5Var.getMeasuredWidth() + qi5Var.getTop();
                    left = qi5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (rk5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    fn5Var2 = fn5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    fn5Var2 = fn5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, fn5Var.getMeasuredWidth(), fn5Var.getClipHeight(), (int) (rk5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((fn5Var2.getClipHeight() - fn5Var2.getMeasuredHeight()) * (1.0f - i83.g.getInterpolation(1.0f - rk5Var.V3))) + fn5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, fn5Var2.getMeasuredWidth(), clipHeight);
                fn5 fn5Var6 = fn5Var2;
                fn5Var6.setProgressToAvatarPreview(rk5Var.P4 ? rk5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - rk5Var.V3) * cm.M(13.0f);
                    fArr[i8 + 4] = cm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                fn5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (rk5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - rk5Var.W3.getMeasuredWidth()) - cm.M(14.0f);
                    if (rk5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, rk5Var.W3.getMeasuredWidth() + measuredWidth2, rk5Var.W3.getMeasuredHeight() + f15, (int) (rk5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    rk5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    rk5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (rk5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (rk5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    rk5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (rk5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (rk5Var.P4 && rk5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - rk5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * rk5Var.V3) + ((1.0f - rk5Var.V3) * y6));
            }
            canvas3.scale(qi5Var.getScaleX(), qi5Var.getScaleY(), qi5Var.getX(), qi5Var.getY());
            canvas3.translate(qi5Var.getX(), qi5Var.getY());
            qi5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rk5 rk5Var = this.h0;
        zh5 zh5Var = rk5Var.n1;
        ii5 ii5Var = rk5Var.d4;
        zj5 zj5Var = rk5Var.I1;
        mi5 mi5Var = rk5Var.S3;
        if (rk5Var.j4) {
            if (view == zj5Var) {
                int childCount = zj5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = zj5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == mi5Var || view == zh5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (rk5.u5 || mi5Var.c != 1.0f || (view != rk5Var.G1 && view != rk5Var.Y1 && view != rk5Var.F1 && view != rk5Var.W2 && view != rk5Var.t3)) {
            if (rk5Var.u4 && view == mi5Var) {
                canvas.save();
                canvas.translate(ii5Var.getX() + mi5Var.getX(), ii5Var.getY() + mi5Var.getY());
                ii5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != rk5Var.r4 && view != rk5Var.W3 && view != rk5Var.L4 && (!rk5Var.c4 || !rk5Var.Y3 || (view != zj5Var && view != zh5Var && view != rk5Var.U1 && view != rk5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = cm.M(74.0f);
        rk5 rk5Var = this.h0;
        ImageReceiver imageReceiver = rk5Var.R1;
        Drawable drawable = rk5Var.X1;
        mi5 mi5Var = rk5Var.S3;
        float f2 = rk5Var.r2 - M;
        int M2 = cm.M(15.0f) + getMeasuredHeight();
        int i = rk5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - rk5Var.u0) / ((M - rk5Var.u0) - cm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        rk5Var.J1();
        if (mi5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                j6c.q0.setColor(rk5Var.N3);
                float f3 = rk5Var.v0;
                float f4 = rk5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - rk5Var.v0;
                float M3 = rk5Var.u0 + paddingTop + cm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
            }
            j6c.q0.setColor(Color.argb((int) (rk5Var.G1.getAlpha() * 255.0f), (int) (Color.red(rk5Var.N3) * 0.8f), (int) (Color.green(rk5Var.N3) * 0.8f), (int) (Color.blue(rk5Var.N3) * 0.8f)));
            canvas.drawRect(rk5Var.v0, 0.0f, getMeasuredWidth() - rk5Var.v0, (int) (rk5Var.i0 * 1.0f), j6c.q0);
            ij5 ij5Var = rk5Var.s2;
            if (ij5Var != null) {
                j6c.q0.setColor(ij5Var.getBackgroundColor());
                canvas.drawRect(rk5Var.v0, 0.0f, getMeasuredWidth() - rk5Var.v0, (int) (rk5Var.i0 * 1.0f), j6c.q0);
            }
        }
        if (mi5Var.c != 0.0f) {
            j6c.q0.setColor(lq2.o(j6c.v0(null, j6c.Pg, false), (int) (mi5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j6c.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - cm.M(30.0f), (getMeasuredHeight() / 2.0f) - cm.M(30.0f), cm.M(60.0f), cm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        rk5 rk5Var = this.h0;
        qi5 qi5Var = rk5Var.r4;
        if (rk5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = rk5Var.W3.getX();
            float y2 = rk5Var.W3.getY();
            float x3 = rk5Var.W3.getX() + rk5Var.W3.getMeasuredWidth();
            float y3 = rk5Var.W3.getY() + rk5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(qi5Var.getX(), qi5Var.getY(), qi5Var.getX() + qi5Var.getMeasuredWidth(), qi5Var.getY() + qi5Var.getMeasuredWidth() + rk5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                rk5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || rk5Var.r2 == 0.0f || motionEvent.getY() >= rk5Var.r2 - cm.M(37.0f) || rk5Var.G1.getAlpha() != 0.0f || rk5Var.X3 || rk5Var.s2 != null || rk5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        rk5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        rk5 rk5Var = this.h0;
        if (rk5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        rk5Var.O0(true);
        return true;
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        rk5 rk5Var = this.h0;
        View view = rk5Var.z4;
        View view2 = rk5Var.y4;
        zh5 zh5Var = rk5Var.n1;
        mi5 mi5Var = rk5Var.S3;
        zj5 zj5Var = rk5Var.I1;
        if (rk5.u5 && this.e0 != rk5Var.x4 && this.f0) {
            f = zj5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = rk5Var.x4;
        mi5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        mi5Var.s = false;
        rk5Var.A1();
        this.f0 = true;
        if (!z2 || zj5Var.getLeft() == f) {
            return;
        }
        float left = f - zj5Var.getLeft();
        zj5Var.setTranslationX(left);
        zh5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = zj5Var.animate().translationX(0.0f).setDuration(350L);
        i83 i83Var = i83.f;
        duration.setInterpolator(i83Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(i83Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(i83Var).start();
        zh5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(i83Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int c;
        rk5 rk5Var = this.h0;
        yi5 yi5Var = rk5Var.y1;
        fi5 fi5Var = rk5Var.F1;
        LinearLayout linearLayout = rk5Var.t3;
        kj5 kj5Var = rk5Var.G1;
        ym5 ym5Var = rk5Var.f4;
        xk5 xk5Var = rk5Var.g4;
        hl4 hl4Var = rk5Var.Q1;
        h7d h7dVar = rk5Var.u1;
        t3b t3bVar = rk5Var.M1;
        View view = rk5Var.Y1;
        View view2 = rk5Var.z4;
        View view3 = rk5Var.y4;
        ArrayList arrayList = rk5Var.Q3;
        t3b t3bVar2 = rk5Var.O1;
        wi5 wi5Var = rk5Var.z1;
        ArrayList arrayList2 = rk5Var.R3;
        bn9 bn9Var = rk5Var.e4;
        mi5 mi5Var = rk5Var.S3;
        zj5 zj5Var = rk5Var.I1;
        ii5 ii5Var = rk5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !cm.R1();
        LaunchActivity launchActivity = rk5Var.a2;
        if (launchActivity != null && cm.I1(launchActivity)) {
            z2 = rk5.t5;
        }
        View.MeasureSpec.getSize(i);
        mi5Var.getClass();
        boolean z3 = cm.R1() && View.MeasureSpec.getSize(i) > size && !rk5Var.d1();
        if (rk5.t5 != z2) {
            rk5.t5 = z2;
            if (h7dVar.getMeasuredWidth() == 0) {
                int i4 = h7dVar.getLayoutParams().width;
            }
            rk5Var.Y = false;
            hl4Var.x1(rk5.t5 ? 6 : 2);
            zj5Var.e0();
            ii5Var.e0();
            this.d0 = true;
            TextView textView = rk5Var.K1;
            if (textView != null) {
                textView.setVisibility(!rk5.t5 ? 0 : 8);
            }
        }
        if (rk5.u5 != z3) {
            rk5.u5 = z3;
            bn9Var.setVisibility(z3 ? 0 : 8);
            zj5Var.e0();
            ii5Var.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            rk5Var.x0(z);
            rk5Var.H1.f();
            xk5Var.G(bn9Var, false);
            if (rk5.u5) {
                ym5Var.I(bn9Var, false);
            }
            bn9Var.setVisibility(rk5.u5 ? 0 : 8);
            ym5Var.H(bn9Var, rk5.u5 && !mi5Var.b, true);
            boolean z4 = rk5.u5;
            rk5Var.E4 = !z4 || mi5Var.b;
            boolean z5 = !z4 && mi5Var.b;
            xk5Var.F(ii5Var, z5);
            ii5Var.setVisibility(z5 ? 0 : 8);
            zj5Var.setVisibility((rk5.u5 || !mi5Var.b) ? 0 : 8);
            hl4Var.x1(rk5.t5 ? 6 : 2);
            rk5Var.G1(false, false);
            zj5Var.e0();
            ii5Var.e0();
            cm.Y3(zj5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            mi5Var.setIsTablet(rk5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((rl5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (rk5Var.d1() ? cm.M(72.0f) : cm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mi5Var.getLayoutParams();
        if (rk5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rk5Var.b2[i6].getLayoutParams();
            if (rk5.u5) {
                layoutParams2.rightMargin = cm.M(328.0f);
            } else {
                layoutParams2.rightMargin = cm.M(8.0f);
            }
        }
        if (bn9Var != null) {
            ((FrameLayout.LayoutParams) bn9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (wi5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) wi5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = cm.M(rk5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) zj5Var.getLayoutParams();
        if (rk5.u5) {
            layoutParams3.gravity = rk5Var.x4 ? 5 : 1;
            layoutParams3.width = cm.M(320.0f);
            int M3 = cm.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = cm.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (rk5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = cm.M(14.0f);
                layoutParams3.rightMargin = cm.M(90.0f);
                layoutParams3.leftMargin = cm.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = cm.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = cm.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = cm.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!rk5.t5 || rk5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (rk5.u5) {
                layoutParams4.gravity = rk5Var.x4 ? 85 : 81;
                layoutParams4.width = cm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (rk5.u5) {
                layoutParams5.gravity = rk5Var.x4 ? 85 : 81;
                layoutParams5.width = cm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (rk5.t5) {
            ii5Var.setPadding(0, cm.M(9.0f), 0, cm.M(9.0f));
        } else {
            ii5Var.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) rk5Var.n1.getLayoutParams();
        if (rk5.u5) {
            layoutParams6.width = cm.M(320.0f);
            layoutParams6.height = cm.M(120.0f);
            layoutParams6.gravity = rk5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (rk5.t5) {
            layoutParams6.width = cm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = cm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!rk5.t5 || rk5.u5) {
            ((FrameLayout.LayoutParams) kj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) fi5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) kj5Var.getLayoutParams()).rightMargin = cm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = cm.M(f);
            ((FrameLayout.LayoutParams) fi5Var.getLayoutParams()).rightMargin = cm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = cm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ii5Var.getLayoutParams();
        if (rk5.t5) {
            if (!((ug6) ii5Var.getLayoutManager()).o) {
                ((ug6) ii5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = cm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = cm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((ug6) ii5Var.getLayoutManager()).o) {
                ((ug6) ii5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = cm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = cm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        yi5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) yi5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (wi5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) wi5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(cm.M(259.0f), (paddingTop / 5) * 3);
        if (rk5.u5) {
            c = 0;
            i3 = 0;
        } else {
            i3 = 0;
            c = ny6.c(8.0f, paddingTop - max, 0);
        }
        if (zj5Var.getPaddingTop() != c || zj5Var.getPaddingBottom() != M) {
            zj5Var.setPadding(i3, c, i3, M);
        }
        if (t3bVar2 != null) {
            int M5 = ((cm.M(60.0f) + (paddingTop - c)) / 2) + c;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) t3bVar.getLayoutParams();
            layoutParams9.topMargin = M5 - cm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) t3bVar2.getLayoutParams();
            layoutParams10.topMargin = cm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) rk5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (cm.M(20.0f) + layoutParams10.topMargin <= size - cm.M(231.0f)) {
                    t3bVar.setVisibility(0);
                    t3bVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            t3bVar.setVisibility(4);
            t3bVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - cm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((rl5) arrayList.get(i7)).g(mi5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            rk5Var.O0(false);
        }
        rk5Var.i4.f = getMeasuredWidth();
        rk5Var.J0();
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
        this.h0.J1();
    }
}
