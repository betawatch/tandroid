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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xf5 extends uwa {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ og5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = og5Var;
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
        ui5 ui5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        ui5 ui5Var2;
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
        og5 og5Var = this.h0;
        View view = og5Var.z4;
        ArrayList arrayList2 = og5Var.Q3;
        hh5 hh5Var = og5Var.U1;
        Paint paint = og5Var.v2;
        ov ovVar = og5Var.d4;
        cf5 cf5Var = og5Var.r4;
        ye5 ye5Var = og5Var.S3;
        qx qxVar = og5Var.I1;
        boolean z3 = true;
        if (og5Var.j4 || og5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || nm.n0) {
            f = 1.0f;
        } else {
            if (og5Var.F4 == null) {
                og5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = apa.o();
                if (o == 1) {
                    M = nm.M(12.0f);
                } else if (o != 2) {
                    M = nm.M(15.0f);
                } else {
                    f4 = nm.p;
                    og5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = apa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = og5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    hh5Var.setBlurRoot(this);
                    RenderNode renderNode2 = og5Var.F4;
                    float f6 = og5Var.G4;
                    hh5Var.Y0 = renderNode2;
                    hh5Var.Z0 = f6;
                    vf6 vf6Var = og5Var.j3;
                    vf6Var.d = this;
                    vf6Var.b = renderNode2;
                    vf6Var.c = f6;
                }
                f4 = M;
                og5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = apa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = og5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                hh5Var.setBlurRoot(this);
                RenderNode renderNode22 = og5Var.F4;
                float f62 = og5Var.G4;
                hh5Var.Y0 = renderNode22;
                hh5Var.Z0 = f62;
                vf6 vf6Var2 = og5Var.j3;
                vf6Var2.d = this;
                vf6Var2.b = renderNode22;
                vf6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / og5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / og5Var.G4);
            og5Var.j4 = true;
            og5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = og5Var.F4.beginRecording();
            float f7 = f / og5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            og5Var.F4.endRecording();
            og5Var.j4 = false;
        }
        for (int i = 0; i < qxVar.getChildCount(); i++) {
            View childAt = qxVar.getChildAt(i);
            if (childAt instanceof ui5) {
                ((ui5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof ug5)) {
                if (childAt.getMeasuredWidth() != qxVar.getMeasuredWidth()) {
                    childAt.setTranslationX((qxVar.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ye5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < ovVar.getChildCount(); i2++) {
                ((sg5) ovVar.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (ovVar.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < qxVar.getChildCount()) {
                View childAt2 = qxVar.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof ug5) {
                        qxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            ug5 ug5Var = (ug5) childAt2;
                            z2 = z3;
                            if (ug5Var.getRenderer() != ye5Var.H) {
                                hashMap2.put(ug5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof ui5) {
                        qxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            ui5 ui5Var3 = (ui5) childAt2;
                            hashMap2.put(ui5Var3.getParticipant(), ui5Var3);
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
                sg5 sg5Var = (sg5) ovVar.getChildAt(i4);
                View view2 = (View) hashMap2.get(sg5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(sg5Var.getParticipant());
                }
                float f8 = ye5Var.c;
                if (!og5Var.C4.k()) {
                    sg5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof ug5) {
                        ug5 ug5Var2 = (ug5) view2;
                        x = (qxVar.getX() + ug5Var2.getLeft()) - ye5Var.getLeft();
                        y = (qxVar.getY() + ug5Var2.getTop()) - ye5Var.getTop();
                        x2 = ovVar.getX() + sg5Var.getLeft();
                        y2 = ovVar.getY() + sg5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((qxVar.getX() + r6.getLeft()) - ye5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((qxVar.getY() + r6.getTop()) - ye5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = ovVar.getX() + sg5Var.getLeft() + (sg5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = ovVar.getY() + sg5Var.getTop() + (sg5Var.getMeasuredHeight() >> 1);
                        ((ui5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    sg5Var.setTranslationX((x - x2) * f9);
                    sg5Var.setTranslationY((y - y2) * f9);
                    sg5Var.setScaleX(1.0f);
                    sg5Var.setScaleY(1.0f);
                    sg5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    sg5Var.setScaleX(1.0f);
                    sg5Var.setScaleY(1.0f);
                    sg5Var.setTranslationX(0.0f);
                    sg5Var.setTranslationY(0.0f);
                    sg5Var.setProgressToFullscreen(1.0f);
                    if (sg5Var.getRenderer() == null) {
                        sg5Var.setAlpha(f8);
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
            nh5 nh5Var = (nh5) arrayList2.get(i5);
            ch9 ch9Var = og5Var.e4;
            jh5 jh5Var = nh5Var.a;
            if (!nh5Var.h && !nh5Var.f && !nh5Var.S) {
                nh5Var.B0 = false;
                float f10 = ye5Var.c;
                if (nh5Var.r || nh5Var.b) {
                    arrayList = arrayList2;
                    ug5 ug5Var3 = nh5Var.c;
                    if (ug5Var3 == null && nh5Var.e == null) {
                        nh5Var.setTranslationX(0.0f);
                        nh5Var.setTranslationY(0.0f);
                    } else {
                        ug5 ug5Var4 = nh5Var.e;
                        if (ug5Var4 != null) {
                            ug5Var3 = ug5Var4;
                        } else {
                            ch9Var = qxVar;
                        }
                        float x3 = ((ch9Var.getX() + ug5Var3.getX()) - nh5Var.getLeft()) - ye5Var.getLeft();
                        float y3 = ((ch9Var.getY() + (ug5Var3.getY() + nm.M(2.0f))) - nh5Var.getTop()) - ye5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        nh5Var.setTranslationX((x3 * f11) + f12);
                        nh5Var.setTranslationY((y3 * f11) + f12);
                    }
                    jh5Var.setRoundCorners(nm.M(8.0f));
                    sg5 sg5Var2 = nh5Var.d;
                    if (sg5Var2 != null) {
                        sg5Var2.setAlpha(f10);
                    }
                    if (!nh5Var.b && nh5Var.c == null && nh5Var.e == null) {
                        nh5Var.setAlpha(f10);
                    } else if (!nh5Var.I) {
                        nh5Var.setAlpha(1.0f);
                    }
                } else {
                    sg5 sg5Var3 = nh5Var.d;
                    if (sg5Var3 != null) {
                        ovVar.getClass();
                        if (RecyclerView.U(sg5Var3) == -1 ? z : false) {
                            nh5Var.setAlpha(nh5Var.d.getAlpha());
                        } else if (nh5Var.c == null) {
                            if (nh5Var.w && !nh5Var.I) {
                                nh5Var.setAlpha(f10);
                            }
                            nh5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            nh5Var.d.setAlpha(1.0f);
                            if (nh5Var.w && !nh5Var.I) {
                                nh5Var.setAlpha(1.0f);
                            }
                        }
                        nh5Var.setTranslationX((ovVar.getX() + nh5Var.d.getX()) - nh5Var.getLeft());
                        float f13 = 1.0f - f10;
                        nh5Var.setTranslationY((ovVar.getY() + (nh5Var.d.getY() + (nm.M(2.0f) * f13))) - nh5Var.getTop());
                        jh5Var.setRoundCorners((nm.M(8.0f) * f13) + (nm.M(13.0f) * f10));
                    } else {
                        ug5 ug5Var5 = nh5Var.c;
                        if (ug5Var5 != null || nh5Var.e != null) {
                            ug5 ug5Var6 = nh5Var.e;
                            if (ug5Var6 == null) {
                                ch9Var = qxVar;
                            } else if (ug5Var5 != null) {
                                arrayList = arrayList2;
                                if (!og5.u5 || nh5Var.y.b) {
                                    ch9Var = qxVar;
                                } else {
                                    ug5Var5 = ug5Var6;
                                }
                                nh5Var.setTranslationX(((ch9Var.getX() + ug5Var5.getX()) - nh5Var.getLeft()) - ye5Var.getLeft());
                                nh5Var.setTranslationY(((ch9Var.getY() + (ug5Var5.getY() + nm.M(2.0f))) - nh5Var.getTop()) - ye5Var.getTop());
                                jh5Var.setRoundCorners(nm.M(8.0f));
                                if (nh5Var.w && !nh5Var.I) {
                                    if (og5.u5) {
                                        nh5Var.B0 = z;
                                        nh5Var.setAlpha(ug5Var5.getAlpha() * (1.0f - f10));
                                    } else if (nh5Var.c != null && nh5Var.e == null) {
                                        nh5Var.setAlpha(ug5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                ug5Var5 = ug5Var6;
                            }
                            arrayList = arrayList2;
                            nh5Var.setTranslationX(((ch9Var.getX() + ug5Var5.getX()) - nh5Var.getLeft()) - ye5Var.getLeft());
                            nh5Var.setTranslationY(((ch9Var.getY() + (ug5Var5.getY() + nm.M(2.0f))) - nh5Var.getTop()) - ye5Var.getTop());
                            jh5Var.setRoundCorners(nm.M(8.0f));
                            if (nh5Var.w) {
                                if (og5.u5) {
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
        boolean z4 = og5.u5;
        View view3 = og5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ye5Var.c);
            view.setAlpha(1.0f - ye5Var.c);
        }
        if (ye5Var.P0) {
            qxVar.setAlpha(f2 - ye5Var.c);
        } else {
            qxVar.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (og5Var.u4) {
            return;
        }
        boolean z5 = og5Var.X3;
        ui5 ui5Var4 = og5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (ui5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), og5Var.K4);
                float y4 = qxVar.getY();
                qxVar.getY();
                qxVar.getMeasuredHeight();
                if (!og5Var.P4) {
                    if (og5Var.O4 == null) {
                        nh5 nh5Var2 = og5Var.N4;
                        if (nh5Var2 == null || !nh5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ye5Var.getX() + og5Var.N4.getX(), ye5Var.getY() + og5Var.N4.getY());
                        og5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ye5Var.getX() + ovVar.getX() + og5Var.O4.getX(), ye5Var.getY() + ovVar.getY() + og5Var.O4.getY());
                    if (og5Var.O4.getRenderer() == null || !og5Var.O4.getRenderer().w || og5Var.O4.getRenderer().b) {
                        og5Var.O4.draw(canvas);
                    } else {
                        og5Var.O4.getRenderer().draw(canvas);
                    }
                    og5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = qxVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = qxVar.getChildAt(i6);
                    if (childAt3 == og5Var.L4) {
                        float max = Math.max(qxVar.getLeft(), childAt3.getX() + qxVar.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + qxVar.getY());
                        float min = Math.min(qxVar.getRight(), childAt3.getX() + qxVar.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(qxVar.getY() + qxVar.getMeasuredHeight(), childAt3.getY() + qxVar.getY() + og5Var.L4.getClipHeight());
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
                            float alpha = og5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((og5Var.L4.getClipHeight() - og5Var.L4.getMeasuredHeight()) * (1.0f - i63.g.getInterpolation(1.0f - alpha))) + og5Var.L4.getMeasuredHeight()));
                            ui5 ui5Var5 = og5Var.L4;
                            paint.getColor();
                            bwa[] bwaVarArr = ui5Var5.d;
                            if (TextUtils.isEmpty(bwaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            bwaVarArr[4].setFullAlpha(alpha);
                            bwaVarArr[4].h(0, 0);
                            ui5Var5.invalidate();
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
        if (ui5Var4 != null) {
            if (og5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), og5Var.K4);
            }
            float y5 = qxVar.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = qxVar.getChildCount();
            float y6 = qxVar.getY() + qxVar.getMeasuredHeight();
            if (og5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        ui5Var = null;
                        break;
                    }
                    View childAt4 = qxVar.getChildAt(i7);
                    ui5Var = og5Var.L4;
                    if (childAt4 == ui5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                ui5Var = og5Var.L4;
            }
            if (ui5Var != null && y5 < y6) {
                canvas3.save();
                if (og5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - og5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * og5Var.V3) + ((1.0f - og5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (og5Var.P4) {
                    measuredWidth = ((cf5Var.getMeasuredWidth() + cf5Var.getTop()) * og5Var.V3) + ((1.0f - og5Var.V3) * (ui5Var.getY() + qxVar.getY()));
                    left = (cf5Var.getLeft() * og5Var.V3) + ((1.0f - og5Var.V3) * (ui5Var.getX() + qxVar.getLeft()));
                } else {
                    measuredWidth = cf5Var.getMeasuredWidth() + cf5Var.getTop();
                    left = cf5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (og5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    ui5Var2 = ui5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    ui5Var2 = ui5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, ui5Var.getMeasuredWidth(), ui5Var.getClipHeight(), (int) (og5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((ui5Var2.getClipHeight() - ui5Var2.getMeasuredHeight()) * (1.0f - i63.g.getInterpolation(1.0f - og5Var.V3))) + ui5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, ui5Var2.getMeasuredWidth(), clipHeight);
                ui5 ui5Var6 = ui5Var2;
                ui5Var6.setProgressToAvatarPreview(og5Var.P4 ? og5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - og5Var.V3) * nm.M(13.0f);
                    fArr[i8 + 4] = nm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                ui5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (og5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - og5Var.W3.getMeasuredWidth()) - nm.M(14.0f);
                    if (og5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, og5Var.W3.getMeasuredWidth() + measuredWidth2, og5Var.W3.getMeasuredHeight() + f15, (int) (og5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    og5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    og5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (og5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (og5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    og5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (og5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (og5Var.P4 && og5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - og5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * og5Var.V3) + ((1.0f - og5Var.V3) * y6));
            }
            canvas3.scale(cf5Var.getScaleX(), cf5Var.getScaleY(), cf5Var.getX(), cf5Var.getY());
            canvas3.translate(cf5Var.getX(), cf5Var.getY());
            cf5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        og5 og5Var = this.h0;
        te5 te5Var = og5Var.n1;
        ov ovVar = og5Var.d4;
        qx qxVar = og5Var.I1;
        ye5 ye5Var = og5Var.S3;
        if (og5Var.j4) {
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
            if (view == ye5Var || view == te5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (og5.u5 || ye5Var.c != 1.0f || (view != og5Var.G1 && view != og5Var.Y1 && view != og5Var.F1 && view != og5Var.W2 && view != og5Var.t3)) {
            if (og5Var.u4 && view == ye5Var) {
                canvas.save();
                canvas.translate(ovVar.getX() + ye5Var.getX(), ovVar.getY() + ye5Var.getY());
                ovVar.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != og5Var.r4 && view != og5Var.W3 && view != og5Var.L4 && (!og5Var.c4 || !og5Var.Y3 || (view != qxVar && view != te5Var && view != og5Var.U1 && view != og5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = nm.M(74.0f);
        og5 og5Var = this.h0;
        ImageReceiver imageReceiver = og5Var.R1;
        Drawable drawable = og5Var.X1;
        ye5 ye5Var = og5Var.S3;
        float f2 = og5Var.r2 - M;
        int M2 = nm.M(15.0f) + getMeasuredHeight();
        int i = og5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - og5Var.u0) / ((M - og5Var.u0) - nm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        og5Var.K1();
        if (ye5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                yle.q0.setColor(og5Var.N3);
                float f3 = og5Var.v0;
                float f4 = og5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - og5Var.v0;
                float M3 = og5Var.u0 + paddingTop + nm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, yle.q0);
            }
            yle.q0.setColor(Color.argb((int) (og5Var.G1.getAlpha() * 255.0f), (int) (Color.red(og5Var.N3) * 0.8f), (int) (Color.green(og5Var.N3) * 0.8f), (int) (Color.blue(og5Var.N3) * 0.8f)));
            canvas.drawRect(og5Var.v0, 0.0f, getMeasuredWidth() - og5Var.v0, (int) (og5Var.i0 * 1.0f), yle.q0);
            lf5 lf5Var = og5Var.s2;
            if (lf5Var != null) {
                yle.q0.setColor(lf5Var.getBackgroundColor());
                canvas.drawRect(og5Var.v0, 0.0f, getMeasuredWidth() - og5Var.v0, (int) (og5Var.i0 * 1.0f), yle.q0);
            }
        }
        if (ye5Var.c != 0.0f) {
            yle.q0.setColor(so2.p(yle.v0(null, yle.Pg, false), (int) (ye5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yle.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - nm.M(30.0f), (getMeasuredHeight() / 2.0f) - nm.M(30.0f), nm.M(60.0f), nm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        og5 og5Var = this.h0;
        cf5 cf5Var = og5Var.r4;
        if (og5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = og5Var.W3.getX();
            float y2 = og5Var.W3.getY();
            float x3 = og5Var.W3.getX() + og5Var.W3.getMeasuredWidth();
            float y3 = og5Var.W3.getY() + og5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(cf5Var.getX(), cf5Var.getY(), cf5Var.getX() + cf5Var.getMeasuredWidth(), cf5Var.getY() + cf5Var.getMeasuredWidth() + og5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                og5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || og5Var.r2 == 0.0f || motionEvent.getY() >= og5Var.r2 - nm.M(37.0f) || og5Var.G1.getAlpha() != 0.0f || og5Var.X3 || og5Var.s2 != null || og5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        og5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        og5 og5Var = this.h0;
        if (og5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        og5Var.P0(true);
        return true;
    }

    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        og5 og5Var = this.h0;
        View view = og5Var.z4;
        View view2 = og5Var.y4;
        te5 te5Var = og5Var.n1;
        ye5 ye5Var = og5Var.S3;
        qx qxVar = og5Var.I1;
        if (og5.u5 && this.e0 != og5Var.x4 && this.f0) {
            f = qxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = og5Var.x4;
        ye5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ye5Var.s = false;
        og5Var.B1();
        this.f0 = true;
        if (!z2 || qxVar.getLeft() == f) {
            return;
        }
        float left = f - qxVar.getLeft();
        qxVar.setTranslationX(left);
        te5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = qxVar.animate().translationX(0.0f).setDuration(350L);
        i63 i63Var = i63.f;
        duration.setInterpolator(i63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(i63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(i63Var).start();
        te5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(i63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        og5 og5Var = this.h0;
        ff5 ff5Var = og5Var.y1;
        h82 h82Var = og5Var.F1;
        LinearLayout linearLayout = og5Var.t3;
        a01 a01Var = og5Var.G1;
        ni5 ni5Var = og5Var.f4;
        tg5 tg5Var = og5Var.g4;
        mi4 mi4Var = og5Var.Q1;
        hnf hnfVar = og5Var.u1;
        bwa bwaVar = og5Var.M1;
        View view = og5Var.Y1;
        View view2 = og5Var.z4;
        View view3 = og5Var.y4;
        ArrayList arrayList = og5Var.Q3;
        bwa bwaVar2 = og5Var.O1;
        ef5 ef5Var = og5Var.z1;
        ArrayList arrayList2 = og5Var.R3;
        ch9 ch9Var = og5Var.e4;
        ye5 ye5Var = og5Var.S3;
        qx qxVar = og5Var.I1;
        ov ovVar = og5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !nm.S1();
        LaunchActivity launchActivity = og5Var.a2;
        if (launchActivity != null && nm.J1(launchActivity)) {
            z2 = og5.t5;
        }
        View.MeasureSpec.getSize(i);
        ye5Var.getClass();
        boolean z3 = nm.S1() && View.MeasureSpec.getSize(i) > size && !og5Var.e1();
        if (og5.t5 != z2) {
            og5.t5 = z2;
            if (hnfVar.getMeasuredWidth() == 0) {
                int i4 = hnfVar.getLayoutParams().width;
            }
            og5Var.Y = false;
            mi4Var.x1(og5.t5 ? 6 : 2);
            qxVar.e0();
            ovVar.e0();
            this.d0 = true;
            TextView textView = og5Var.K1;
            if (textView != null) {
                textView.setVisibility(!og5.t5 ? 0 : 8);
            }
        }
        if (og5.u5 != z3) {
            og5.u5 = z3;
            ch9Var.setVisibility(z3 ? 0 : 8);
            qxVar.e0();
            ovVar.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            og5Var.z0(z);
            og5Var.H1.f();
            tg5Var.G(ch9Var, false);
            if (og5.u5) {
                ni5Var.I(ch9Var, false);
            }
            ch9Var.setVisibility(og5.u5 ? 0 : 8);
            ni5Var.H(ch9Var, og5.u5 && !ye5Var.b, true);
            boolean z4 = og5.u5;
            og5Var.E4 = !z4 || ye5Var.b;
            boolean z5 = !z4 && ye5Var.b;
            tg5Var.F(ovVar, z5);
            ovVar.setVisibility(z5 ? 0 : 8);
            qxVar.setVisibility((og5.u5 || !ye5Var.b) ? 0 : 8);
            mi4Var.x1(og5.t5 ? 6 : 2);
            og5Var.H1(false, false);
            qxVar.e0();
            ovVar.e0();
            nm.a4(qxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ye5Var.setIsTablet(og5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((nh5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (og5Var.e1() ? nm.M(72.0f) : nm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ye5Var.getLayoutParams();
        if (og5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) og5Var.b2[i6].getLayoutParams();
            if (og5.u5) {
                layoutParams2.rightMargin = nm.M(328.0f);
            } else {
                layoutParams2.rightMargin = nm.M(8.0f);
            }
        }
        if (ch9Var != null) {
            ((FrameLayout.LayoutParams) ch9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ef5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ef5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = nm.M(og5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qxVar.getLayoutParams();
        if (og5.u5) {
            layoutParams3.gravity = og5Var.x4 ? 5 : 1;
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
            if (og5.t5) {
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
        if (!og5.t5 || og5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (og5.u5) {
                layoutParams4.gravity = og5Var.x4 ? 85 : 81;
                layoutParams4.width = nm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (og5.u5) {
                layoutParams5.gravity = og5Var.x4 ? 85 : 81;
                layoutParams5.width = nm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (og5.t5) {
            ovVar.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
        } else {
            ovVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) og5Var.n1.getLayoutParams();
        if (og5.u5) {
            layoutParams6.width = nm.M(320.0f);
            layoutParams6.height = nm.M(120.0f);
            layoutParams6.gravity = og5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (og5.t5) {
            layoutParams6.width = nm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = nm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!og5.t5 || og5.u5) {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) h82Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = nm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = nm.M(f);
            ((FrameLayout.LayoutParams) h82Var.getLayoutParams()).rightMargin = nm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = nm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ovVar.getLayoutParams();
        if (og5.t5) {
            if (!((xb6) ovVar.getLayoutManager()).o) {
                ((xb6) ovVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = nm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = nm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((xb6) ovVar.getLayoutManager()).o) {
                ((xb6) ovVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = nm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = nm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ff5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ff5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ef5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ef5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(nm.M(259.0f), (paddingTop / 5) * 3);
        if (og5.u5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = zt6.e(8.0f, paddingTop - max, 0);
        }
        if (qxVar.getPaddingTop() != e || qxVar.getPaddingBottom() != M) {
            qxVar.setPadding(i3, e, i3, M);
        }
        if (bwaVar2 != null) {
            int M5 = ((nm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) bwaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - nm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) bwaVar2.getLayoutParams();
            layoutParams10.topMargin = nm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) og5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (nm.M(20.0f) + layoutParams10.topMargin <= size - nm.M(231.0f)) {
                    bwaVar.setVisibility(0);
                    bwaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            bwaVar.setVisibility(4);
            bwaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - nm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((nh5) arrayList.get(i7)).g(ye5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            og5Var.P0(false);
        }
        og5Var.i4.f = getMeasuredWidth();
        og5Var.K0();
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
