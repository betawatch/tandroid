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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zc5 extends kua {
    public boolean T;
    public final RectF U;
    public int V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public final HashMap c0;
    public final /* synthetic */ td5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.d0 = td5Var;
        this.T = false;
        this.U = new RectF();
        this.c0 = new HashMap();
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
        ig5 ig5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        ig5 ig5Var2;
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
        td5 td5Var = this.d0;
        View view = td5Var.w4;
        ArrayList arrayList2 = td5Var.N3;
        ne5 ne5Var = td5Var.R1;
        Paint paint = td5Var.s2;
        kb5 kb5Var = td5Var.a4;
        sb5 sb5Var = td5Var.o4;
        ob5 ob5Var = td5Var.P3;
        bd5 bd5Var = td5Var.F1;
        boolean z3 = true;
        if (td5Var.g4 || td5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || ul.n0) {
            f = 1.0f;
        } else {
            if (td5Var.C4 == null) {
                td5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = fma.o();
                if (o == 1) {
                    M = ul.M(12.0f);
                } else if (o != 2) {
                    M = ul.M(15.0f);
                } else {
                    f4 = ul.p;
                    td5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = fma.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = td5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    ne5Var.setBlurRoot(this);
                    RenderNode renderNode2 = td5Var.C4;
                    float f6 = td5Var.D4;
                    ne5Var.V0 = renderNode2;
                    ne5Var.W0 = f6;
                    ld6 ld6Var = td5Var.g3;
                    ld6Var.d = this;
                    ld6Var.b = renderNode2;
                    ld6Var.c = f6;
                }
                f4 = M;
                td5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = fma.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = td5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                ne5Var.setBlurRoot(this);
                RenderNode renderNode22 = td5Var.C4;
                float f62 = td5Var.D4;
                ne5Var.V0 = renderNode22;
                ne5Var.W0 = f62;
                ld6 ld6Var2 = td5Var.g3;
                ld6Var2.d = this;
                ld6Var2.b = renderNode22;
                ld6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / td5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / td5Var.D4);
            td5Var.g4 = true;
            td5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = td5Var.C4.beginRecording();
            float f7 = f / td5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            td5Var.C4.endRecording();
            td5Var.g4 = false;
        }
        for (int i = 0; i < bd5Var.getChildCount(); i++) {
            View childAt = bd5Var.getChildAt(i);
            if (childAt instanceof ig5) {
                ((ig5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof ae5)) {
                if (childAt.getMeasuredWidth() != bd5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((bd5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ob5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < kb5Var.getChildCount(); i2++) {
                ((yd5) kb5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (kb5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.c0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < bd5Var.getChildCount()) {
                View childAt2 = bd5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof ae5) {
                        bd5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            ae5 ae5Var = (ae5) childAt2;
                            z2 = z3;
                            if (ae5Var.getRenderer() != ob5Var.E) {
                                hashMap2.put(ae5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof ig5) {
                        bd5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            ig5 ig5Var3 = (ig5) childAt2;
                            hashMap2.put(ig5Var3.getParticipant(), ig5Var3);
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
            while (i4 < kb5Var.getChildCount()) {
                yd5 yd5Var = (yd5) kb5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(yd5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(yd5Var.getParticipant());
                }
                float f8 = ob5Var.c;
                if (!td5Var.z4.k()) {
                    yd5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof ae5) {
                        ae5 ae5Var2 = (ae5) view2;
                        x = (bd5Var.getX() + ae5Var2.getLeft()) - ob5Var.getLeft();
                        y = (bd5Var.getY() + ae5Var2.getTop()) - ob5Var.getTop();
                        x2 = kb5Var.getX() + yd5Var.getLeft();
                        y2 = kb5Var.getY() + yd5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((bd5Var.getX() + r6.getLeft()) - ob5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((bd5Var.getY() + r6.getTop()) - ob5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = kb5Var.getX() + yd5Var.getLeft() + (yd5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = kb5Var.getY() + yd5Var.getTop() + (yd5Var.getMeasuredHeight() >> 1);
                        ((ig5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    yd5Var.setTranslationX((x - x2) * f9);
                    yd5Var.setTranslationY((y - y2) * f9);
                    yd5Var.setScaleX(1.0f);
                    yd5Var.setScaleY(1.0f);
                    yd5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    yd5Var.setScaleX(1.0f);
                    yd5Var.setScaleY(1.0f);
                    yd5Var.setTranslationX(0.0f);
                    yd5Var.setTranslationY(0.0f);
                    yd5Var.setProgressToFullscreen(1.0f);
                    if (yd5Var.getRenderer() == null) {
                        yd5Var.setAlpha(f8);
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
            te5 te5Var = (te5) arrayList2.get(i5);
            ce9 ce9Var = td5Var.b4;
            pe5 pe5Var = te5Var.a;
            if (!te5Var.h && !te5Var.f && !te5Var.P) {
                te5Var.y0 = false;
                float f10 = ob5Var.c;
                if (te5Var.r || te5Var.b) {
                    arrayList = arrayList2;
                    ae5 ae5Var3 = te5Var.c;
                    if (ae5Var3 == null && te5Var.e == null) {
                        te5Var.setTranslationX(0.0f);
                        te5Var.setTranslationY(0.0f);
                    } else {
                        ae5 ae5Var4 = te5Var.e;
                        if (ae5Var4 != null) {
                            ae5Var3 = ae5Var4;
                        } else {
                            ce9Var = bd5Var;
                        }
                        float x3 = ((ce9Var.getX() + ae5Var3.getX()) - te5Var.getLeft()) - ob5Var.getLeft();
                        float y3 = ((ce9Var.getY() + (ae5Var3.getY() + ul.M(2.0f))) - te5Var.getTop()) - ob5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        te5Var.setTranslationX((x3 * f11) + f12);
                        te5Var.setTranslationY((y3 * f11) + f12);
                    }
                    pe5Var.setRoundCorners(ul.M(8.0f));
                    yd5 yd5Var2 = te5Var.d;
                    if (yd5Var2 != null) {
                        yd5Var2.setAlpha(f10);
                    }
                    if (!te5Var.b && te5Var.c == null && te5Var.e == null) {
                        te5Var.setAlpha(f10);
                    } else if (!te5Var.F) {
                        te5Var.setAlpha(1.0f);
                    }
                } else {
                    yd5 yd5Var3 = te5Var.d;
                    if (yd5Var3 != null) {
                        kb5Var.getClass();
                        if (RecyclerView.S(yd5Var3) == -1 ? z : false) {
                            te5Var.setAlpha(te5Var.d.getAlpha());
                        } else if (te5Var.c == null) {
                            if (te5Var.w && !te5Var.F) {
                                te5Var.setAlpha(f10);
                            }
                            te5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            te5Var.d.setAlpha(1.0f);
                            if (te5Var.w && !te5Var.F) {
                                te5Var.setAlpha(1.0f);
                            }
                        }
                        te5Var.setTranslationX((kb5Var.getX() + te5Var.d.getX()) - te5Var.getLeft());
                        float f13 = 1.0f - f10;
                        te5Var.setTranslationY((kb5Var.getY() + (te5Var.d.getY() + (ul.M(2.0f) * f13))) - te5Var.getTop());
                        pe5Var.setRoundCorners((ul.M(8.0f) * f13) + (ul.M(13.0f) * f10));
                    } else {
                        ae5 ae5Var5 = te5Var.c;
                        if (ae5Var5 != null || te5Var.e != null) {
                            ae5 ae5Var6 = te5Var.e;
                            if (ae5Var6 == null) {
                                ce9Var = bd5Var;
                            } else if (ae5Var5 != null) {
                                arrayList = arrayList2;
                                if (!td5.r5 || te5Var.y.b) {
                                    ce9Var = bd5Var;
                                } else {
                                    ae5Var5 = ae5Var6;
                                }
                                te5Var.setTranslationX(((ce9Var.getX() + ae5Var5.getX()) - te5Var.getLeft()) - ob5Var.getLeft());
                                te5Var.setTranslationY(((ce9Var.getY() + (ae5Var5.getY() + ul.M(2.0f))) - te5Var.getTop()) - ob5Var.getTop());
                                pe5Var.setRoundCorners(ul.M(8.0f));
                                if (te5Var.w && !te5Var.F) {
                                    if (td5.r5) {
                                        te5Var.y0 = z;
                                        te5Var.setAlpha(ae5Var5.getAlpha() * (1.0f - f10));
                                    } else if (te5Var.c != null && te5Var.e == null) {
                                        te5Var.setAlpha(ae5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                ae5Var5 = ae5Var6;
                            }
                            arrayList = arrayList2;
                            te5Var.setTranslationX(((ce9Var.getX() + ae5Var5.getX()) - te5Var.getLeft()) - ob5Var.getLeft());
                            te5Var.setTranslationY(((ce9Var.getY() + (ae5Var5.getY() + ul.M(2.0f))) - te5Var.getTop()) - ob5Var.getTop());
                            pe5Var.setRoundCorners(ul.M(8.0f));
                            if (te5Var.w) {
                                if (td5.r5) {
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
        boolean z4 = td5.r5;
        View view3 = td5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ob5Var.c);
            view.setAlpha(1.0f - ob5Var.c);
        }
        if (ob5Var.M0) {
            bd5Var.setAlpha(f2 - ob5Var.c);
        } else {
            bd5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (td5Var.r4) {
            return;
        }
        boolean z5 = td5Var.U3;
        ig5 ig5Var4 = td5Var.I4;
        RectF rectF = this.U;
        if (!z5) {
            if (ig5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), td5Var.H4);
                float y4 = bd5Var.getY();
                bd5Var.getY();
                bd5Var.getMeasuredHeight();
                if (!td5Var.M4) {
                    if (td5Var.L4 == null) {
                        te5 te5Var2 = td5Var.K4;
                        if (te5Var2 == null || !te5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ob5Var.getX() + td5Var.K4.getX(), ob5Var.getY() + td5Var.K4.getY());
                        td5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ob5Var.getX() + kb5Var.getX() + td5Var.L4.getX(), ob5Var.getY() + kb5Var.getY() + td5Var.L4.getY());
                    if (td5Var.L4.getRenderer() == null || !td5Var.L4.getRenderer().w || td5Var.L4.getRenderer().b) {
                        td5Var.L4.draw(canvas);
                    } else {
                        td5Var.L4.getRenderer().draw(canvas);
                    }
                    td5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = bd5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = bd5Var.getChildAt(i6);
                    if (childAt3 == td5Var.I4) {
                        float max = Math.max(bd5Var.getLeft(), childAt3.getX() + bd5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + bd5Var.getY());
                        float min = Math.min(bd5Var.getRight(), childAt3.getX() + bd5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(bd5Var.getY() + bd5Var.getMeasuredHeight(), childAt3.getY() + bd5Var.getY() + td5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + bd5Var.getLeft(), childAt3.getY() + bd5Var.getY());
                            float alpha = td5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((td5Var.I4.getClipHeight() - td5Var.I4.getMeasuredHeight()) * (1.0f - n63.g.getInterpolation(1.0f - alpha))) + td5Var.I4.getMeasuredHeight()));
                            ig5 ig5Var5 = td5Var.I4;
                            paint.getColor();
                            tta[] ttaVarArr = ig5Var5.d;
                            if (TextUtils.isEmpty(ttaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            ttaVarArr[4].setFullAlpha(alpha);
                            ttaVarArr[4].h(0, 0);
                            ig5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (ig5Var4 != null) {
            if (td5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), td5Var.H4);
            }
            float y5 = bd5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = bd5Var.getChildCount();
            float y6 = bd5Var.getY() + bd5Var.getMeasuredHeight();
            if (td5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        ig5Var = null;
                        break;
                    }
                    View childAt4 = bd5Var.getChildAt(i7);
                    ig5Var = td5Var.I4;
                    if (childAt4 == ig5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                ig5Var = td5Var.I4;
            }
            if (ig5Var != null && y5 < y6) {
                canvas3.save();
                if (td5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - td5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * td5Var.S3) + ((1.0f - td5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (td5Var.M4) {
                    measuredWidth = ((sb5Var.getMeasuredWidth() + sb5Var.getTop()) * td5Var.S3) + ((1.0f - td5Var.S3) * (ig5Var.getY() + bd5Var.getY()));
                    left = (sb5Var.getLeft() * td5Var.S3) + ((1.0f - td5Var.S3) * (ig5Var.getX() + bd5Var.getLeft()));
                } else {
                    measuredWidth = sb5Var.getMeasuredWidth() + sb5Var.getTop();
                    left = sb5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (td5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    ig5Var2 = ig5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    ig5Var2 = ig5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, ig5Var.getMeasuredWidth(), ig5Var.getClipHeight(), (int) (td5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((ig5Var2.getClipHeight() - ig5Var2.getMeasuredHeight()) * (1.0f - n63.g.getInterpolation(1.0f - td5Var.S3))) + ig5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, ig5Var2.getMeasuredWidth(), clipHeight);
                ig5 ig5Var6 = ig5Var2;
                ig5Var6.setProgressToAvatarPreview(td5Var.M4 ? td5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - td5Var.S3) * ul.M(13.0f);
                    fArr[i8 + 4] = ul.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                ig5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (td5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - td5Var.T3.getMeasuredWidth()) - ul.M(14.0f);
                    if (td5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, td5Var.T3.getMeasuredWidth() + measuredWidth2, td5Var.T3.getMeasuredHeight() + f15, (int) (td5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    td5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    td5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (td5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (td5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    td5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (td5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (td5Var.M4 && td5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - td5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * td5Var.S3) + ((1.0f - td5Var.S3) * y6));
            }
            canvas3.scale(sb5Var.getScaleX(), sb5Var.getScaleY(), sb5Var.getX(), sb5Var.getY());
            canvas3.translate(sb5Var.getX(), sb5Var.getY());
            sb5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td5 td5Var = this.d0;
        bb5 bb5Var = td5Var.k1;
        kb5 kb5Var = td5Var.a4;
        bd5 bd5Var = td5Var.F1;
        ob5 ob5Var = td5Var.P3;
        if (td5Var.g4) {
            if (view == bd5Var) {
                int childCount = bd5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bd5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ob5Var || view == bb5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (td5.r5 || ob5Var.c != 1.0f || (view != td5Var.D1 && view != td5Var.V1 && view != td5Var.C1 && view != td5Var.T2 && view != td5Var.q3)) {
            if (td5Var.r4 && view == ob5Var) {
                canvas.save();
                canvas.translate(kb5Var.getX() + ob5Var.getX(), kb5Var.getY() + ob5Var.getY());
                kb5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != td5Var.o4 && view != td5Var.T3 && view != td5Var.I4 && (!td5Var.Z3 || !td5Var.V3 || (view != bd5Var && view != bb5Var && view != td5Var.R1 && view != td5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0.O1.I();
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = ul.M(74.0f);
        td5 td5Var = this.d0;
        ImageReceiver imageReceiver = td5Var.O1;
        Drawable drawable = td5Var.U1;
        ob5 ob5Var = td5Var.P3;
        float f2 = td5Var.o2 - M;
        int M2 = ul.M(15.0f) + getMeasuredHeight();
        int i = td5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - td5Var.r0) / ((M - td5Var.r0) - ul.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        td5Var.J1();
        if (ob5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                svb.s0.setColor(td5Var.K3);
                float f3 = td5Var.s0;
                float f4 = td5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - td5Var.s0;
                float M3 = td5Var.r0 + paddingTop + ul.M(24.0f);
                RectF rectF = this.U;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
            }
            svb.s0.setColor(Color.argb((int) (td5Var.D1.getAlpha() * 255.0f), (int) (Color.red(td5Var.K3) * 0.8f), (int) (Color.green(td5Var.K3) * 0.8f), (int) (Color.blue(td5Var.K3) * 0.8f)));
            canvas.drawRect(td5Var.s0, 0.0f, getMeasuredWidth() - td5Var.s0, (int) (td5Var.f0 * 1.0f), svb.s0);
            kc5 kc5Var = td5Var.p2;
            if (kc5Var != null) {
                svb.s0.setColor(kc5Var.getBackgroundColor());
                canvas.drawRect(td5Var.s0, 0.0f, getMeasuredWidth() - td5Var.s0, (int) (td5Var.f0 * 1.0f), svb.s0);
            }
        }
        if (ob5Var.c != 0.0f) {
            svb.s0.setColor(qo2.o(svb.x0(null, svb.Vg, false), (int) (ob5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), svb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - ul.M(30.0f), (getMeasuredHeight() / 2.0f) - ul.M(30.0f), ul.M(60.0f), ul.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        td5 td5Var = this.d0;
        sb5 sb5Var = td5Var.o4;
        if (td5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = td5Var.T3.getX();
            float y2 = td5Var.T3.getY();
            float x3 = td5Var.T3.getX() + td5Var.T3.getMeasuredWidth();
            float y3 = td5Var.T3.getY() + td5Var.T3.getMeasuredHeight();
            RectF rectF = this.U;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(sb5Var.getX(), sb5Var.getY(), sb5Var.getX() + sb5Var.getMeasuredWidth(), sb5Var.getY() + sb5Var.getMeasuredWidth() + td5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                td5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || td5Var.o2 == 0.0f || motionEvent.getY() >= td5Var.o2 - ul.M(37.0f) || td5Var.D1.getAlpha() != 0.0f || td5Var.U3 || td5Var.p2 != null || td5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        td5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        td5 td5Var = this.d0;
        if (td5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        td5Var.O0(true);
        return true;
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        td5 td5Var = this.d0;
        View view = td5Var.w4;
        View view2 = td5Var.v4;
        bb5 bb5Var = td5Var.k1;
        ob5 ob5Var = td5Var.P3;
        bd5 bd5Var = td5Var.F1;
        if (td5.r5 && this.a0 != td5Var.u4 && this.b0) {
            f = bd5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.a0 = td5Var.u4;
        ob5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ob5Var.s = false;
        td5Var.A1();
        this.b0 = true;
        if (!z2 || bd5Var.getLeft() == f) {
            return;
        }
        float left = f - bd5Var.getLeft();
        bd5Var.setTranslationX(left);
        bb5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = bd5Var.animate().translationX(0.0f).setDuration(350L);
        n63 n63Var = n63.f;
        duration.setInterpolator(n63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(n63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(n63Var).start();
        bb5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(n63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        td5 td5Var = this.d0;
        ac5 ac5Var = td5Var.v1;
        hb5 hb5Var = td5Var.C1;
        LinearLayout linearLayout = td5Var.q3;
        mc5 mc5Var = td5Var.D1;
        bg5 bg5Var = td5Var.c4;
        zd5 zd5Var = td5Var.d4;
        zg4 zg4Var = td5Var.N1;
        juc jucVar = td5Var.r1;
        tta ttaVar = td5Var.J1;
        View view = td5Var.V1;
        View view2 = td5Var.w4;
        View view3 = td5Var.v4;
        ArrayList arrayList = td5Var.N3;
        tta ttaVar2 = td5Var.L1;
        yb5 yb5Var = td5Var.w1;
        ArrayList arrayList2 = td5Var.O3;
        ce9 ce9Var = td5Var.b4;
        ob5 ob5Var = td5Var.P3;
        bd5 bd5Var = td5Var.F1;
        kb5 kb5Var = td5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.T = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !ul.Q1();
        LaunchActivity launchActivity = td5Var.X1;
        if (launchActivity != null && ul.H1(launchActivity)) {
            z2 = td5.q5;
        }
        View.MeasureSpec.getSize(i);
        ob5Var.getClass();
        boolean z3 = ul.Q1() && View.MeasureSpec.getSize(i) > size && !td5Var.d1();
        if (td5.q5 != z2) {
            td5.q5 = z2;
            if (jucVar.getMeasuredWidth() == 0) {
                int i4 = jucVar.getLayoutParams().width;
            }
            td5Var.V = false;
            zg4Var.x1(td5.q5 ? 6 : 2);
            bd5Var.c0();
            kb5Var.c0();
            this.W = true;
            TextView textView = td5Var.H1;
            if (textView != null) {
                textView.setVisibility(!td5.q5 ? 0 : 8);
            }
        }
        if (td5.r5 != z3) {
            td5.r5 = z3;
            ce9Var.setVisibility(z3 ? 0 : 8);
            bd5Var.c0();
            kb5Var.c0();
            z = true;
            this.W = true;
        } else {
            z = true;
        }
        if (this.W) {
            td5Var.y0(z);
            td5Var.E1.f();
            zd5Var.G(ce9Var, false);
            if (td5.r5) {
                bg5Var.I(ce9Var, false);
            }
            ce9Var.setVisibility(td5.r5 ? 0 : 8);
            bg5Var.H(ce9Var, td5.r5 && !ob5Var.b, true);
            boolean z4 = td5.r5;
            td5Var.B4 = !z4 || ob5Var.b;
            boolean z5 = !z4 && ob5Var.b;
            zd5Var.F(kb5Var, z5);
            kb5Var.setVisibility(z5 ? 0 : 8);
            bd5Var.setVisibility((td5.r5 || !ob5Var.b) ? 0 : 8);
            zg4Var.x1(td5.q5 ? 6 : 2);
            td5Var.G1(false, false);
            bd5Var.c0();
            kb5Var.c0();
            ul.X3(bd5Var);
            this.W = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ob5Var.setIsTablet(td5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((te5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (td5Var.d1() ? ul.M(72.0f) : ul.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ob5Var.getLayoutParams();
        if (td5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) td5Var.Y1[i6].getLayoutParams();
            if (td5.r5) {
                layoutParams2.rightMargin = ul.M(328.0f);
            } else {
                layoutParams2.rightMargin = ul.M(8.0f);
            }
        }
        if (ce9Var != null) {
            ((FrameLayout.LayoutParams) ce9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (yb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = ul.M(td5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bd5Var.getLayoutParams();
        if (td5.r5) {
            layoutParams3.gravity = td5Var.u4 ? 5 : 1;
            layoutParams3.width = ul.M(320.0f);
            int M3 = ul.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = ul.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (td5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = ul.M(14.0f);
                layoutParams3.rightMargin = ul.M(90.0f);
                layoutParams3.leftMargin = ul.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = ul.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = ul.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = ul.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!td5.q5 || td5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (td5.r5) {
                layoutParams4.gravity = td5Var.u4 ? 85 : 81;
                layoutParams4.width = ul.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (td5.r5) {
                layoutParams5.gravity = td5Var.u4 ? 85 : 81;
                layoutParams5.width = ul.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (td5.q5) {
            kb5Var.setPadding(0, ul.M(9.0f), 0, ul.M(9.0f));
        } else {
            kb5Var.setPadding(ul.M(9.0f), 0, ul.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) td5Var.k1.getLayoutParams();
        if (td5.r5) {
            layoutParams6.width = ul.M(320.0f);
            layoutParams6.height = ul.M(120.0f);
            layoutParams6.gravity = td5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (td5.q5) {
            layoutParams6.width = ul.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = ul.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!td5.q5 || td5.r5) {
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) hb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = ul.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = ul.M(f);
            ((FrameLayout.LayoutParams) hb5Var.getLayoutParams()).rightMargin = ul.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = ul.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) kb5Var.getLayoutParams();
        if (td5.q5) {
            if (!((l96) kb5Var.getLayoutManager()).o) {
                ((l96) kb5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = ul.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = ul.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((l96) kb5Var.getLayoutManager()).o) {
                ((l96) kb5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = ul.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = ul.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ac5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ac5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (yb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(ul.M(259.0f), (paddingTop / 5) * 3);
        if (td5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = ez6.e(8.0f, paddingTop - max, 0);
        }
        if (bd5Var.getPaddingTop() != e || bd5Var.getPaddingBottom() != M) {
            bd5Var.setPadding(i3, e, i3, M);
        }
        if (ttaVar2 != null) {
            int M5 = ((ul.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) ttaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - ul.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) ttaVar2.getLayoutParams();
            layoutParams10.topMargin = ul.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) td5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (ul.M(20.0f) + layoutParams10.topMargin <= size - ul.M(231.0f)) {
                    ttaVar.setVisibility(0);
                    ttaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            ttaVar.setVisibility(4);
            ttaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - ul.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((te5) arrayList.get(i7)).g(ob5Var.b, true);
        }
        this.T = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.V) {
            this.V = measuredHeight;
            td5Var.O0(false);
        }
        td5Var.f4.f = getMeasuredWidth();
        td5Var.J0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d0.J1();
    }
}
