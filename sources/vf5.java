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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vf5 extends zua {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ mg5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = mg5Var;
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
        si5 si5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        si5 si5Var2;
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
        mg5 mg5Var = this.h0;
        View view = mg5Var.z4;
        ArrayList arrayList2 = mg5Var.Q3;
        fh5 fh5Var = mg5Var.U1;
        Paint paint = mg5Var.v2;
        ov ovVar = mg5Var.d4;
        af5 af5Var = mg5Var.r4;
        we5 we5Var = mg5Var.S3;
        qx qxVar = mg5Var.I1;
        boolean z3 = true;
        if (mg5Var.j4 || mg5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || nm.n0) {
            f = 1.0f;
        } else {
            if (mg5Var.F4 == null) {
                mg5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = fna.o();
                if (o == 1) {
                    M = nm.M(12.0f);
                } else if (o != 2) {
                    M = nm.M(15.0f);
                } else {
                    f4 = nm.p;
                    mg5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = fna.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = mg5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    fh5Var.setBlurRoot(this);
                    RenderNode renderNode2 = mg5Var.F4;
                    float f6 = mg5Var.G4;
                    fh5Var.Y0 = renderNode2;
                    fh5Var.Z0 = f6;
                    rf6 rf6Var = mg5Var.j3;
                    rf6Var.d = this;
                    rf6Var.b = renderNode2;
                    rf6Var.c = f6;
                }
                f4 = M;
                mg5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = fna.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = mg5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                fh5Var.setBlurRoot(this);
                RenderNode renderNode22 = mg5Var.F4;
                float f62 = mg5Var.G4;
                fh5Var.Y0 = renderNode22;
                fh5Var.Z0 = f62;
                rf6 rf6Var2 = mg5Var.j3;
                rf6Var2.d = this;
                rf6Var2.b = renderNode22;
                rf6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / mg5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / mg5Var.G4);
            mg5Var.j4 = true;
            mg5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = mg5Var.F4.beginRecording();
            float f7 = f / mg5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            mg5Var.F4.endRecording();
            mg5Var.j4 = false;
        }
        for (int i = 0; i < qxVar.getChildCount(); i++) {
            View childAt = qxVar.getChildAt(i);
            if (childAt instanceof si5) {
                ((si5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof sg5)) {
                if (childAt.getMeasuredWidth() != qxVar.getMeasuredWidth()) {
                    childAt.setTranslationX((qxVar.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (we5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < ovVar.getChildCount(); i2++) {
                ((qg5) ovVar.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (ovVar.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < qxVar.getChildCount()) {
                View childAt2 = qxVar.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof sg5) {
                        qxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            sg5 sg5Var = (sg5) childAt2;
                            z2 = z3;
                            if (sg5Var.getRenderer() != we5Var.H) {
                                hashMap2.put(sg5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof si5) {
                        qxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            si5 si5Var3 = (si5) childAt2;
                            hashMap2.put(si5Var3.getParticipant(), si5Var3);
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
            while (i4 < ovVar.getChildCount()) {
                qg5 qg5Var = (qg5) ovVar.getChildAt(i4);
                View view2 = (View) hashMap2.get(qg5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(qg5Var.getParticipant());
                }
                float f8 = we5Var.c;
                if (!mg5Var.C4.k()) {
                    qg5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof sg5) {
                        sg5 sg5Var2 = (sg5) view2;
                        x = (qxVar.getX() + sg5Var2.getLeft()) - we5Var.getLeft();
                        y = (qxVar.getY() + sg5Var2.getTop()) - we5Var.getTop();
                        x2 = ovVar.getX() + qg5Var.getLeft();
                        y2 = ovVar.getY() + qg5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((qxVar.getX() + r6.getLeft()) - we5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((qxVar.getY() + r6.getTop()) - we5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = ovVar.getX() + qg5Var.getLeft() + (qg5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = ovVar.getY() + qg5Var.getTop() + (qg5Var.getMeasuredHeight() >> 1);
                        ((si5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    qg5Var.setTranslationX((x - x2) * f9);
                    qg5Var.setTranslationY((y - y2) * f9);
                    qg5Var.setScaleX(1.0f);
                    qg5Var.setScaleY(1.0f);
                    qg5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    qg5Var.setScaleX(1.0f);
                    qg5Var.setScaleY(1.0f);
                    qg5Var.setTranslationX(0.0f);
                    qg5Var.setTranslationY(0.0f);
                    qg5Var.setProgressToFullscreen(1.0f);
                    if (qg5Var.getRenderer() == null) {
                        qg5Var.setAlpha(f8);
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
            lh5 lh5Var = (lh5) arrayList2.get(i5);
            kf9 kf9Var = mg5Var.e4;
            hh5 hh5Var = lh5Var.a;
            if (!lh5Var.h && !lh5Var.f && !lh5Var.S) {
                lh5Var.B0 = false;
                float f10 = we5Var.c;
                if (lh5Var.r || lh5Var.b) {
                    arrayList = arrayList2;
                    sg5 sg5Var3 = lh5Var.c;
                    if (sg5Var3 == null && lh5Var.e == null) {
                        lh5Var.setTranslationX(0.0f);
                        lh5Var.setTranslationY(0.0f);
                    } else {
                        sg5 sg5Var4 = lh5Var.e;
                        if (sg5Var4 != null) {
                            sg5Var3 = sg5Var4;
                        } else {
                            kf9Var = qxVar;
                        }
                        float x3 = ((kf9Var.getX() + sg5Var3.getX()) - lh5Var.getLeft()) - we5Var.getLeft();
                        float y3 = ((kf9Var.getY() + (sg5Var3.getY() + nm.M(2.0f))) - lh5Var.getTop()) - we5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        lh5Var.setTranslationX((x3 * f11) + f12);
                        lh5Var.setTranslationY((y3 * f11) + f12);
                    }
                    hh5Var.setRoundCorners(nm.M(8.0f));
                    qg5 qg5Var2 = lh5Var.d;
                    if (qg5Var2 != null) {
                        qg5Var2.setAlpha(f10);
                    }
                    if (!lh5Var.b && lh5Var.c == null && lh5Var.e == null) {
                        lh5Var.setAlpha(f10);
                    } else if (!lh5Var.I) {
                        lh5Var.setAlpha(1.0f);
                    }
                } else {
                    qg5 qg5Var3 = lh5Var.d;
                    if (qg5Var3 != null) {
                        ovVar.getClass();
                        if (RecyclerView.U(qg5Var3) == -1 ? z : false) {
                            lh5Var.setAlpha(lh5Var.d.getAlpha());
                        } else if (lh5Var.c == null) {
                            if (lh5Var.w && !lh5Var.I) {
                                lh5Var.setAlpha(f10);
                            }
                            lh5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            lh5Var.d.setAlpha(1.0f);
                            if (lh5Var.w && !lh5Var.I) {
                                lh5Var.setAlpha(1.0f);
                            }
                        }
                        lh5Var.setTranslationX((ovVar.getX() + lh5Var.d.getX()) - lh5Var.getLeft());
                        float f13 = 1.0f - f10;
                        lh5Var.setTranslationY((ovVar.getY() + (lh5Var.d.getY() + (nm.M(2.0f) * f13))) - lh5Var.getTop());
                        hh5Var.setRoundCorners((nm.M(8.0f) * f13) + (nm.M(13.0f) * f10));
                    } else {
                        sg5 sg5Var5 = lh5Var.c;
                        if (sg5Var5 != null || lh5Var.e != null) {
                            sg5 sg5Var6 = lh5Var.e;
                            if (sg5Var6 == null) {
                                kf9Var = qxVar;
                            } else if (sg5Var5 != null) {
                                arrayList = arrayList2;
                                if (!mg5.u5 || lh5Var.y.b) {
                                    kf9Var = qxVar;
                                } else {
                                    sg5Var5 = sg5Var6;
                                }
                                lh5Var.setTranslationX(((kf9Var.getX() + sg5Var5.getX()) - lh5Var.getLeft()) - we5Var.getLeft());
                                lh5Var.setTranslationY(((kf9Var.getY() + (sg5Var5.getY() + nm.M(2.0f))) - lh5Var.getTop()) - we5Var.getTop());
                                hh5Var.setRoundCorners(nm.M(8.0f));
                                if (lh5Var.w && !lh5Var.I) {
                                    if (mg5.u5) {
                                        lh5Var.B0 = z;
                                        lh5Var.setAlpha(sg5Var5.getAlpha() * (1.0f - f10));
                                    } else if (lh5Var.c != null && lh5Var.e == null) {
                                        lh5Var.setAlpha(sg5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                sg5Var5 = sg5Var6;
                            }
                            arrayList = arrayList2;
                            lh5Var.setTranslationX(((kf9Var.getX() + sg5Var5.getX()) - lh5Var.getLeft()) - we5Var.getLeft());
                            lh5Var.setTranslationY(((kf9Var.getY() + (sg5Var5.getY() + nm.M(2.0f))) - lh5Var.getTop()) - we5Var.getTop());
                            hh5Var.setRoundCorners(nm.M(8.0f));
                            if (lh5Var.w) {
                                if (mg5.u5) {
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
        boolean z4 = mg5.u5;
        View view3 = mg5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - we5Var.c);
            view.setAlpha(1.0f - we5Var.c);
        }
        if (we5Var.P0) {
            qxVar.setAlpha(f2 - we5Var.c);
        } else {
            qxVar.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (mg5Var.u4) {
            return;
        }
        boolean z5 = mg5Var.X3;
        si5 si5Var4 = mg5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (si5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), mg5Var.K4);
                float y4 = qxVar.getY();
                qxVar.getY();
                qxVar.getMeasuredHeight();
                if (!mg5Var.P4) {
                    if (mg5Var.O4 == null) {
                        lh5 lh5Var2 = mg5Var.N4;
                        if (lh5Var2 == null || !lh5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(we5Var.getX() + mg5Var.N4.getX(), we5Var.getY() + mg5Var.N4.getY());
                        mg5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(we5Var.getX() + ovVar.getX() + mg5Var.O4.getX(), we5Var.getY() + ovVar.getY() + mg5Var.O4.getY());
                    if (mg5Var.O4.getRenderer() == null || !mg5Var.O4.getRenderer().w || mg5Var.O4.getRenderer().b) {
                        mg5Var.O4.draw(canvas);
                    } else {
                        mg5Var.O4.getRenderer().draw(canvas);
                    }
                    mg5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = qxVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = qxVar.getChildAt(i6);
                    if (childAt3 == mg5Var.L4) {
                        float max = Math.max(qxVar.getLeft(), childAt3.getX() + qxVar.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + qxVar.getY());
                        float min = Math.min(qxVar.getRight(), childAt3.getX() + qxVar.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(qxVar.getY() + qxVar.getMeasuredHeight(), childAt3.getY() + qxVar.getY() + mg5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + qxVar.getLeft(), childAt3.getY() + qxVar.getY());
                            float alpha = mg5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((mg5Var.L4.getClipHeight() - mg5Var.L4.getMeasuredHeight()) * (1.0f - h63.g.getInterpolation(1.0f - alpha))) + mg5Var.L4.getMeasuredHeight()));
                            si5 si5Var5 = mg5Var.L4;
                            paint.getColor();
                            hua[] huaVarArr = si5Var5.d;
                            if (TextUtils.isEmpty(huaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            huaVarArr[4].setFullAlpha(alpha);
                            huaVarArr[4].h(0, 0);
                            si5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (si5Var4 != null) {
            if (mg5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), mg5Var.K4);
            }
            float y5 = qxVar.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = qxVar.getChildCount();
            float y6 = qxVar.getY() + qxVar.getMeasuredHeight();
            if (mg5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        si5Var = null;
                        break;
                    }
                    View childAt4 = qxVar.getChildAt(i7);
                    si5Var = mg5Var.L4;
                    if (childAt4 == si5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                si5Var = mg5Var.L4;
            }
            if (si5Var != null && y5 < y6) {
                canvas3.save();
                if (mg5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - mg5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * mg5Var.V3) + ((1.0f - mg5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (mg5Var.P4) {
                    measuredWidth = ((af5Var.getMeasuredWidth() + af5Var.getTop()) * mg5Var.V3) + ((1.0f - mg5Var.V3) * (si5Var.getY() + qxVar.getY()));
                    left = (af5Var.getLeft() * mg5Var.V3) + ((1.0f - mg5Var.V3) * (si5Var.getX() + qxVar.getLeft()));
                } else {
                    measuredWidth = af5Var.getMeasuredWidth() + af5Var.getTop();
                    left = af5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (mg5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    si5Var2 = si5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    si5Var2 = si5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, si5Var.getMeasuredWidth(), si5Var.getClipHeight(), (int) (mg5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((si5Var2.getClipHeight() - si5Var2.getMeasuredHeight()) * (1.0f - h63.g.getInterpolation(1.0f - mg5Var.V3))) + si5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, si5Var2.getMeasuredWidth(), clipHeight);
                si5 si5Var6 = si5Var2;
                si5Var6.setProgressToAvatarPreview(mg5Var.P4 ? mg5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - mg5Var.V3) * nm.M(13.0f);
                    fArr[i8 + 4] = nm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                si5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (mg5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - mg5Var.W3.getMeasuredWidth()) - nm.M(14.0f);
                    if (mg5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, mg5Var.W3.getMeasuredWidth() + measuredWidth2, mg5Var.W3.getMeasuredHeight() + f15, (int) (mg5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    mg5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    mg5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (mg5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (mg5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    mg5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (mg5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (mg5Var.P4 && mg5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - mg5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * mg5Var.V3) + ((1.0f - mg5Var.V3) * y6));
            }
            canvas3.scale(af5Var.getScaleX(), af5Var.getScaleY(), af5Var.getX(), af5Var.getY());
            canvas3.translate(af5Var.getX(), af5Var.getY());
            af5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mg5 mg5Var = this.h0;
        re5 re5Var = mg5Var.n1;
        ov ovVar = mg5Var.d4;
        qx qxVar = mg5Var.I1;
        we5 we5Var = mg5Var.S3;
        if (mg5Var.j4) {
            if (view == qxVar) {
                int childCount = qxVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = qxVar.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == we5Var || view == re5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (mg5.u5 || we5Var.c != 1.0f || (view != mg5Var.G1 && view != mg5Var.Y1 && view != mg5Var.F1 && view != mg5Var.W2 && view != mg5Var.t3)) {
            if (mg5Var.u4 && view == we5Var) {
                canvas.save();
                canvas.translate(ovVar.getX() + we5Var.getX(), ovVar.getY() + we5Var.getY());
                ovVar.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != mg5Var.r4 && view != mg5Var.W3 && view != mg5Var.L4 && (!mg5Var.c4 || !mg5Var.Y3 || (view != qxVar && view != re5Var && view != mg5Var.U1 && view != mg5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = nm.M(74.0f);
        mg5 mg5Var = this.h0;
        ImageReceiver imageReceiver = mg5Var.R1;
        Drawable drawable = mg5Var.X1;
        we5 we5Var = mg5Var.S3;
        float f2 = mg5Var.r2 - M;
        int M2 = nm.M(15.0f) + getMeasuredHeight();
        int i = mg5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - mg5Var.u0) / ((M - mg5Var.u0) - nm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        mg5Var.K1();
        if (we5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                aje.q0.setColor(mg5Var.N3);
                float f3 = mg5Var.v0;
                float f4 = mg5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - mg5Var.v0;
                float M3 = mg5Var.u0 + paddingTop + nm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
            }
            aje.q0.setColor(Color.argb((int) (mg5Var.G1.getAlpha() * 255.0f), (int) (Color.red(mg5Var.N3) * 0.8f), (int) (Color.green(mg5Var.N3) * 0.8f), (int) (Color.blue(mg5Var.N3) * 0.8f)));
            canvas.drawRect(mg5Var.v0, 0.0f, getMeasuredWidth() - mg5Var.v0, (int) (mg5Var.i0 * 1.0f), aje.q0);
            jf5 jf5Var = mg5Var.s2;
            if (jf5Var != null) {
                aje.q0.setColor(jf5Var.getBackgroundColor());
                canvas.drawRect(mg5Var.v0, 0.0f, getMeasuredWidth() - mg5Var.v0, (int) (mg5Var.i0 * 1.0f), aje.q0);
            }
        }
        if (we5Var.c != 0.0f) {
            aje.q0.setColor(ro2.p(aje.v0(null, aje.Pg, false), (int) (we5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), aje.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - nm.M(30.0f), (getMeasuredHeight() / 2.0f) - nm.M(30.0f), nm.M(60.0f), nm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mg5 mg5Var = this.h0;
        af5 af5Var = mg5Var.r4;
        if (mg5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = mg5Var.W3.getX();
            float y2 = mg5Var.W3.getY();
            float x3 = mg5Var.W3.getX() + mg5Var.W3.getMeasuredWidth();
            float y3 = mg5Var.W3.getY() + mg5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(af5Var.getX(), af5Var.getY(), af5Var.getX() + af5Var.getMeasuredWidth(), af5Var.getY() + af5Var.getMeasuredWidth() + mg5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                mg5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || mg5Var.r2 == 0.0f || motionEvent.getY() >= mg5Var.r2 - nm.M(37.0f) || mg5Var.G1.getAlpha() != 0.0f || mg5Var.X3 || mg5Var.s2 != null || mg5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        mg5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        mg5 mg5Var = this.h0;
        if (mg5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        mg5Var.P0(true);
        return true;
    }

    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        mg5 mg5Var = this.h0;
        View view = mg5Var.z4;
        View view2 = mg5Var.y4;
        re5 re5Var = mg5Var.n1;
        we5 we5Var = mg5Var.S3;
        qx qxVar = mg5Var.I1;
        if (mg5.u5 && this.e0 != mg5Var.x4 && this.f0) {
            f = qxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = mg5Var.x4;
        we5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        we5Var.s = false;
        mg5Var.B1();
        this.f0 = true;
        if (!z2 || qxVar.getLeft() == f) {
            return;
        }
        float left = f - qxVar.getLeft();
        qxVar.setTranslationX(left);
        re5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = qxVar.animate().translationX(0.0f).setDuration(350L);
        h63 h63Var = h63.f;
        duration.setInterpolator(h63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(h63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(h63Var).start();
        re5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(h63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        mg5 mg5Var = this.h0;
        df5 df5Var = mg5Var.y1;
        g82 g82Var = mg5Var.F1;
        LinearLayout linearLayout = mg5Var.t3;
        a01 a01Var = mg5Var.G1;
        li5 li5Var = mg5Var.f4;
        rg5 rg5Var = mg5Var.g4;
        li4 li4Var = mg5Var.Q1;
        mjf mjfVar = mg5Var.u1;
        hua huaVar = mg5Var.M1;
        View view = mg5Var.Y1;
        View view2 = mg5Var.z4;
        View view3 = mg5Var.y4;
        ArrayList arrayList = mg5Var.Q3;
        hua huaVar2 = mg5Var.O1;
        cf5 cf5Var = mg5Var.z1;
        ArrayList arrayList2 = mg5Var.R3;
        kf9 kf9Var = mg5Var.e4;
        we5 we5Var = mg5Var.S3;
        qx qxVar = mg5Var.I1;
        ov ovVar = mg5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !nm.S1();
        LaunchActivity launchActivity = mg5Var.a2;
        if (launchActivity != null && nm.J1(launchActivity)) {
            z2 = mg5.t5;
        }
        View.MeasureSpec.getSize(i);
        we5Var.getClass();
        boolean z3 = nm.S1() && View.MeasureSpec.getSize(i) > size && !mg5Var.e1();
        if (mg5.t5 != z2) {
            mg5.t5 = z2;
            if (mjfVar.getMeasuredWidth() == 0) {
                int i4 = mjfVar.getLayoutParams().width;
            }
            mg5Var.Y = false;
            li4Var.x1(mg5.t5 ? 6 : 2);
            qxVar.e0();
            ovVar.e0();
            this.d0 = true;
            TextView textView = mg5Var.K1;
            if (textView != null) {
                textView.setVisibility(!mg5.t5 ? 0 : 8);
            }
        }
        if (mg5.u5 != z3) {
            mg5.u5 = z3;
            kf9Var.setVisibility(z3 ? 0 : 8);
            qxVar.e0();
            ovVar.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            mg5Var.z0(z);
            mg5Var.H1.f();
            rg5Var.G(kf9Var, false);
            if (mg5.u5) {
                li5Var.I(kf9Var, false);
            }
            kf9Var.setVisibility(mg5.u5 ? 0 : 8);
            li5Var.H(kf9Var, mg5.u5 && !we5Var.b, true);
            boolean z4 = mg5.u5;
            mg5Var.E4 = !z4 || we5Var.b;
            boolean z5 = !z4 && we5Var.b;
            rg5Var.F(ovVar, z5);
            ovVar.setVisibility(z5 ? 0 : 8);
            qxVar.setVisibility((mg5.u5 || !we5Var.b) ? 0 : 8);
            li4Var.x1(mg5.t5 ? 6 : 2);
            mg5Var.H1(false, false);
            qxVar.e0();
            ovVar.e0();
            nm.a4(qxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            we5Var.setIsTablet(mg5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((lh5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (mg5Var.e1() ? nm.M(72.0f) : nm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) we5Var.getLayoutParams();
        if (mg5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mg5Var.b2[i6].getLayoutParams();
            if (mg5.u5) {
                layoutParams2.rightMargin = nm.M(328.0f);
            } else {
                layoutParams2.rightMargin = nm.M(8.0f);
            }
        }
        if (kf9Var != null) {
            ((FrameLayout.LayoutParams) kf9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (cf5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) cf5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = nm.M(mg5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qxVar.getLayoutParams();
        if (mg5.u5) {
            layoutParams3.gravity = mg5Var.x4 ? 5 : 1;
            layoutParams3.width = nm.M(320.0f);
            int M3 = nm.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = nm.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (mg5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = nm.M(14.0f);
                layoutParams3.rightMargin = nm.M(90.0f);
                layoutParams3.leftMargin = nm.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = nm.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = nm.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = nm.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!mg5.t5 || mg5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (mg5.u5) {
                layoutParams4.gravity = mg5Var.x4 ? 85 : 81;
                layoutParams4.width = nm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (mg5.u5) {
                layoutParams5.gravity = mg5Var.x4 ? 85 : 81;
                layoutParams5.width = nm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (mg5.t5) {
            ovVar.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
        } else {
            ovVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) mg5Var.n1.getLayoutParams();
        if (mg5.u5) {
            layoutParams6.width = nm.M(320.0f);
            layoutParams6.height = nm.M(120.0f);
            layoutParams6.gravity = mg5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (mg5.t5) {
            layoutParams6.width = nm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = nm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!mg5.t5 || mg5.u5) {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) g82Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = nm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = nm.M(f);
            ((FrameLayout.LayoutParams) g82Var.getLayoutParams()).rightMargin = nm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = nm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ovVar.getLayoutParams();
        if (mg5.t5) {
            if (!((tb6) ovVar.getLayoutManager()).o) {
                ((tb6) ovVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = nm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = nm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((tb6) ovVar.getLayoutManager()).o) {
                ((tb6) ovVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = nm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = nm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        df5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) df5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (cf5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) cf5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(nm.M(259.0f), (paddingTop / 5) * 3);
        if (mg5.u5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = ss6.e(8.0f, paddingTop - max, 0);
        }
        if (qxVar.getPaddingTop() != e || qxVar.getPaddingBottom() != M) {
            qxVar.setPadding(i3, e, i3, M);
        }
        if (huaVar2 != null) {
            int M5 = ((nm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) huaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - nm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) huaVar2.getLayoutParams();
            layoutParams10.topMargin = nm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) mg5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (nm.M(20.0f) + layoutParams10.topMargin <= size - nm.M(231.0f)) {
                    huaVar.setVisibility(0);
                    huaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            huaVar.setVisibility(4);
            huaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - nm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((lh5) arrayList.get(i7)).g(we5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            mg5Var.P0(false);
        }
        mg5Var.i4.f = getMeasuredWidth();
        mg5Var.K0();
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
