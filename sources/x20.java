// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x20 extends gg9 {
    public final /* synthetic */ byte g3 = 1;
    public boolean h3;
    public final /* synthetic */ Object i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(p30 p30Var, Activity activity) {
        super(activity, null);
        this.i3 = p30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da  */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r1v15, types: [j72] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF, long j) {
        int i;
        int i2;
        float[] fArr;
        char c;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        int i4;
        float f5;
        int i5;
        float height;
        float f6;
        kc5 kc5Var;
        float f7;
        float f8;
        int i6;
        Canvas canvas2;
        int childCount;
        int i7;
        int i8;
        int i9;
        float f9;
        boolean z;
        int i10;
        int i11;
        float f10;
        float f11;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.i3;
        float[] fArr2 = chatAttachAlertPhotoLayout.c1;
        float[] fArr3 = chatAttachAlertPhotoLayout.d1;
        ic5 ic5Var = chatAttachAlertPhotoLayout.a1;
        ic5Var.j();
        kc5 kc5Var2 = ic5Var.c;
        int i12 = 0;
        while (true) {
            int i13 = 1;
            if (i12 > 1) {
                return;
            }
            int i14 = 1;
            while (i14 <= 3) {
                float f12 = i14 != i13 ? i14 != 2 ? i14 != 3 ? 0.0f : kc5Var2.z : 1.0f - kc5Var2.z : 1.0f;
                if (f12 > 0.0f) {
                    kc5 kc5Var3 = ic5Var.c;
                    boolean z2 = 0;
                    if (kc5Var3.f && kc5Var3.d(i12, -1) == i14 && kc5Var3.k(i12, -1, fArr2)) {
                        f = fArr2[0];
                        f3 = fArr2[i13];
                        c = 2;
                        float f13 = kc5Var3.w;
                        f2 = f + f13;
                        i3 = i13;
                        f4 = (f13 * 2.0f) + kc5Var3.x + f3;
                    } else {
                        c = 2;
                        i3 = i13;
                        f = Float.MAX_VALUE;
                        f2 = -3.4028235E38f;
                        f3 = Float.MAX_VALUE;
                        f4 = -3.4028235E38f;
                    }
                    int childCount2 = getChildCount();
                    fArr = fArr3;
                    int i15 = 0;
                    float f14 = f3;
                    float f15 = f2;
                    while (true) {
                        i4 = TLObject.FLAG_31;
                        if (i15 >= childCount2) {
                            break;
                        }
                        float f16 = f12;
                        int i16 = childCount2;
                        int c1 = chatAttachAlertPhotoLayout.c1(getChildAt(i15));
                        if (c1 == Integer.MIN_VALUE || c1 == -1 || kc5Var3.d(i12, c1) != i14 || !kc5Var3.k(i12, c1, fArr2)) {
                            i11 = i14;
                            f10 = f15;
                        } else {
                            int i17 = c1 == -2 ? i3 : 0;
                            f = Math.min(f, i17 != 0 ? 0.0f : fArr2[0]);
                            f14 = Math.min(f14, fArr2[i3]);
                            if (i17 != 0) {
                                f11 = getWidth();
                                i11 = i14;
                            } else {
                                i11 = i14;
                                f11 = fArr2[0] + kc5Var3.w;
                            }
                            f10 = Math.max(f15, f11);
                            f4 = Math.max(f4, fArr2[i3] + (i17 != 0 ? r6.getHeight() : kc5Var3.w));
                        }
                        f15 = f10;
                        i15++;
                        f12 = f16;
                        childCount2 = i16;
                        i14 = i11;
                    }
                    i = i14;
                    float f17 = f12;
                    float f18 = f15;
                    fArr[0] = Math.max(f, 0.0f);
                    fArr[i3] = Math.max(f14, rectF != null ? rectF.top : 0.0f);
                    fArr[c] = Math.min(f18, getWidth());
                    float min = Math.min(f4, rectF != null ? rectF.bottom : getHeight());
                    fArr[3] = min;
                    if (fArr[0] >= fArr[c] || fArr[i3] >= min) {
                        i2 = i3;
                    } else {
                        int saveCount = canvas.getSaveCount();
                        if (f17 < 1.0f) {
                            f5 = 0.0f;
                            i5 = i;
                            canvas.saveLayerAlpha(fArr[0], fArr[i3], fArr[c], fArr[3], (int) (255.0f * f17));
                        } else {
                            f5 = 0.0f;
                            i5 = i;
                        }
                        kc5 kc5Var4 = ic5Var.c;
                        float f19 = kc5Var4.w;
                        if (rectF != null) {
                            float f20 = rectF.top;
                            height = rectF.bottom;
                            f6 = f20;
                        } else {
                            height = getHeight();
                            f6 = f5;
                        }
                        float f21 = height;
                        float e = kc5Var4.e();
                        int[] iArr = kc5Var4.d;
                        int i18 = kc5Var4.r;
                        float g = kc5.g(iArr[i18], iArr[i18 + 1], kc5Var4.z) + e;
                        if (kc5Var4.f && kc5Var4.d(i12, -1) == i5 && kc5Var4.k(i12, -1, fArr2)) {
                            float f22 = kc5Var4.x + (kc5Var4.w * 2.0f);
                            float f23 = fArr2[i3];
                            if (f23 < f21 && f23 + f22 > f6) {
                                i6 = i5;
                                f7 = e;
                                kc5Var = kc5Var4;
                                f8 = g;
                                chatAttachAlertPhotoLayout.f0.k(canvas, fArr2[0], f23, f19, f22, rectF != null ? i3 : 0);
                                canvas2 = canvas;
                                childCount = getChildCount();
                                i7 = 0;
                                while (i7 < childCount) {
                                    View childAt = getChildAt(i7);
                                    int c12 = chatAttachAlertPhotoLayout.c1(childAt);
                                    if (c12 == i4 || c12 == -1 || childAt.getWidth() <= 0) {
                                        i8 = childCount;
                                        i9 = i7;
                                        f9 = f19;
                                        z = z2;
                                        i10 = i6;
                                    } else {
                                        kc5 kc5Var5 = kc5Var;
                                        i8 = childCount;
                                        int i19 = i6;
                                        if (kc5Var5.d(i12, c12) == i19 && kc5Var5.k(i12, c12, fArr2)) {
                                            float f24 = fArr2[z2];
                                            i10 = i19;
                                            float f25 = fArr2[1];
                                            canvas2.save();
                                            i9 = i7;
                                            if (c12 != -2) {
                                                float max = Math.max(f24, f7);
                                                float f26 = f24 + f19;
                                                f9 = f19;
                                                float f27 = f8;
                                                float min2 = Math.min(f26, f27);
                                                f8 = f27;
                                                if (f25 <= f21) {
                                                    float f28 = f25 + f9;
                                                    if (f28 >= f6 && min2 > max) {
                                                        kc5Var = kc5Var5;
                                                        float width = f9 / childAt.getWidth();
                                                        canvas2.clipRect(max, f25, min2, f28);
                                                        canvas2.translate(f24, f25);
                                                        canvas2.scale(width, width);
                                                        canvas2.translate(-childAt.getLeft(), -childAt.getTop());
                                                    }
                                                }
                                                kc5Var = kc5Var5;
                                                z = z2;
                                                canvas2.restore();
                                            } else if (f25 > f21 || childAt.getHeight() + f25 < f6) {
                                                canvas2.restore();
                                            } else {
                                                canvas2.translate(0.0f, f25 - childAt.getTop());
                                                f9 = f19;
                                                kc5Var = kc5Var5;
                                            }
                                            this.h3 = true;
                                            drawChild(canvas2, childAt, j);
                                            z = z2;
                                            this.h3 = z;
                                            canvas2.restore();
                                        } else {
                                            i10 = i19;
                                            i9 = i7;
                                        }
                                        f9 = f19;
                                        kc5Var = kc5Var5;
                                        z = z2;
                                    }
                                    z2 = z;
                                    i7 = i9 + 1;
                                    childCount = i8;
                                    f19 = f9;
                                    i6 = i10;
                                    i4 = TLObject.FLAG_31;
                                }
                                i = i6;
                                i2 = 1;
                                chatAttachAlertPhotoLayout.t0(canvas2, f17 >= 1.0f ? true : z2, i12);
                                canvas2.restoreToCount(saveCount);
                            }
                        }
                        kc5Var = kc5Var4;
                        f7 = e;
                        f8 = g;
                        i6 = i5;
                        canvas2 = canvas;
                        childCount = getChildCount();
                        i7 = 0;
                        while (i7 < childCount) {
                        }
                        i = i6;
                        i2 = 1;
                        chatAttachAlertPhotoLayout.t0(canvas2, f17 >= 1.0f ? true : z2, i12);
                        canvas2.restoreToCount(saveCount);
                    }
                } else {
                    i = i14;
                    i2 = i13;
                    fArr = fArr3;
                }
                i13 = i2;
                i14 = i + 1;
                fArr3 = fArr;
            }
            i12++;
        }
    }

    @Override // gg9
    public final boolean K0(float f) {
        switch (this.g3) {
            case 0:
                p30 p30Var = (p30) this.i3;
                return f < p30Var.t1.getY() - ((float) p30Var.n1.getTop());
            default:
                return super.K0(f);
        }
    }

    @Override // gg9
    public final void P0(Canvas canvas, RectF rectF, long j) {
        switch (this.g3) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.i3;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (chatAttachAlertPhotoLayout.D0()) {
                    int itemDecorationCount = getItemDecorationCount();
                    for (int i = 0; i < itemDecorationCount; i++) {
                        Object a0 = a0(i);
                        if (a0 instanceof kp5) {
                            ((kp5) a0).e(canvas, rectF);
                        }
                    }
                    G1(canvas, rectF, j);
                    break;
                } else {
                    super.P0(canvas, rectF, j);
                    break;
                }
            default:
                super.P0(canvas, rectF, j);
                break;
        }
    }

    @Override // gg9, kp5
    public final void a(xob xobVar, RectF rectF) {
        switch (this.g3) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.i3;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (!chatAttachAlertPhotoLayout.D0()) {
                    super.a(xobVar, rectF);
                    break;
                } else {
                    xobVar.b = true;
                    break;
                }
            default:
                super.a(xobVar, rectF);
                break;
        }
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 1:
                super.dispatchDraw(canvas);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.i3;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (chatAttachAlertPhotoLayout.D0()) {
                    G1(canvas, null, getDrawingTime());
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 1:
                if (!this.h3) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.i3;
                    boolean z = ChatAttachAlertPhotoLayout.W1;
                    if (chatAttachAlertPhotoLayout.D0() && (view.getLayoutParams() instanceof tg9)) {
                    }
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((ChatAttachAlertPhotoLayout) this.i3).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.i3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                p30 p30Var = (p30) obj;
                int i5 = p30Var.h2;
                if (i5 != -1 && !p30Var.i1.o0) {
                    this.h3 = true;
                    p30Var.o1.g1(i5, p30Var.i2 - p30Var.n1.getPaddingTop());
                    super.onLayout(false, i, i2, i3, i4);
                    this.h3 = false;
                    p30Var.h2 = -1;
                    break;
                } else if (p30Var.g2) {
                    p30Var.g2 = false;
                    this.h3 = true;
                    if (p30Var.H0(true)) {
                        super.onLayout(false, i, i2, i3, i4);
                    }
                    this.h3 = false;
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                ic5 ic5Var = chatAttachAlertPhotoLayout.a1;
                if (ic5Var != null) {
                    ic5Var.h = false;
                    if (ic5Var.e == 3) {
                        ic5Var.e = (byte) 0;
                        ic5Var.i();
                        ekd ekdVar = ic5Var.b;
                        int i6 = ic5Var.j;
                        ekdVar.L2(i6, i6 != ic5Var.f);
                    }
                }
                chatAttachAlertPhotoLayout.X0();
                PhotoViewer.r0().r();
                break;
        }
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((ChatAttachAlertPhotoLayout) this.i3).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g3) {
            case 0:
                if (!this.h3) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, cyb cybVar) {
        super(context, cybVar);
        this.i3 = chatAttachAlertPhotoLayout;
    }
}
