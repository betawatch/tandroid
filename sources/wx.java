// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.Layout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wx extends FrameLayout implements ex3, e5c {
    public static final /* synthetic */ int c0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public boolean N;
    public final int O;
    public TL_iv.pageBlockVideo P;
    public xx Q;
    public TL_iv.PageBlock R;
    public TLRPC.Document S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final ev5 a;
    public ih7 a0;
    public final dz b;
    public boolean b0;
    public ay c;
    public ay d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final iz h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final dw s;
    public final byte w;
    public boolean x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public wx(Context context, ev5 ev5Var, dz dzVar, int i) {
        super(context);
        this.a = ev5Var;
        this.b = dzVar;
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.e = imageReceiver;
        imageReceiver.J0 = true;
        imageReceiver.K0 = true;
        this.w = i;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.r = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.O = gx3.q(((o) ev5Var).b0).k();
        dw dwVar = new dw(context, ev5Var, dzVar, 1);
        this.s = dwVar;
        iz izVar = new iz(context);
        this.h = izVar;
        izVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        izVar.addView(textureView, eff.e(-1, -2, 1));
        frameLayout.addView(izVar, eff.e(-1, -1, 17));
        addView(frameLayout, eff.c(-2.0f, -1));
        addView(dwVar, eff.c(-2.0f, -1));
    }

    private int getIconForCurrentState() {
        int i = this.M;
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 8;
        }
        return i == 3 ? 0 : 4;
    }

    @Override // ex3
    public final void G(boolean z) {
        e(false);
    }

    @Override // ex3
    public final void S(String str) {
        this.r.n(true, 1.0f);
        if (!this.T) {
            e(true);
        } else {
            this.M = 2;
            a();
        }
    }

    public final void a() {
        int i = ((o) this.a).b0;
        int i2 = this.M;
        ImageReceiver imageReceiver = this.e;
        RadialProgress2 radialProgress2 = this.r;
        if (i2 == 0) {
            this.W = false;
            radialProgress2.n(false, 0.0f);
            boolean z = this.T;
            dz dzVar = this.b;
            if (z) {
                imageReceiver.Y(tz5.b(this.S), null, tz5.c(mk4.y(this.S.thumbs, 40, false, null, false), this.S), "80_80_b", null, this.S.size, null, dzVar.I, 1);
            } else {
                mk4.I(i).a0(this.S, dzVar.I, 1, 1);
            }
            this.M = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                imageReceiver.x0 = true;
                imageReceiver.v0(false);
                this.M = -1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                return;
            }
            return;
        }
        this.W = true;
        if (this.T) {
            imageReceiver.c();
        } else {
            mk4.I(i).g(this.S);
        }
        this.M = 0;
        radialProgress2.setIcon(getIconForCurrentState(), false, true);
        invalidate();
    }

    public final void b(TL_iv.pageBlockVideo pageblockvideo, xx xxVar, boolean z, boolean z2) {
        ev5 ev5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.P;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (ev5Var = this.a).x) != null && ev5Var.y == this) {
            jv6 jv6Var = ev5Var.H;
            long j = pageblockvideo2.video_id;
            xx a = xx.a(videoPlayerHolderBase, this);
            this.Q = a;
            jv6Var.k(j, a);
        }
        this.P = pageblockvideo;
        this.Q = xxVar;
        TLRPC.Document document = null;
        this.R = null;
        this.U = z;
        dz dzVar = this.b;
        if (dzVar != null) {
            document = cz.a(dzVar.I, pageblockvideo.video_id);
            this.S = document;
        } else {
            this.S = null;
        }
        this.T = qh7.W4(document) || qh7.E3(this.S, false);
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(xx xxVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        xx xxVar2 = this.Q;
        if (xxVar2 != null && (bitmap2 = xxVar.b) != null && (bitmap3 = xxVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            xxVar2 = this.Q;
            xxVar2.b = null;
        }
        if (xxVar2 != null && xxVar.b == null && (bitmap = xxVar2.b) != null) {
            xxVar.a = xxVar2.a;
            xxVar.b = bitmap;
        }
        this.Q = xxVar;
    }

    public final void d() {
        VideoPlayerHolderBase videoPlayerHolderBase;
        int visibility = getVisibility();
        ImageReceiver imageReceiver = this.e;
        if (visibility == 0 && isAttachedToWindow()) {
            if (this.b0) {
                return;
            }
            this.b0 = true;
            imageReceiver.H();
            e(false);
            return;
        }
        if (this.b0) {
            this.b0 = false;
            TL_iv.pageBlockVideo pageblockvideo = this.P;
            ev5 ev5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = ev5Var.x) != null && ev5Var.y == this) {
                jv6 jv6Var = ev5Var.H;
                long j = pageblockvideo.video_id;
                xx a = xx.a(videoPlayerHolderBase, this);
                c(a);
                jv6Var.k(j, a);
            }
            imageReceiver.J();
            gx3.q(((o) ev5Var).b0).v(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        int i = ((o) this.a).b0;
        String t = mk4.t(null, this.S);
        mk4.I(i);
        File L = mk4.L(this.S);
        mk4.I(i);
        boolean z2 = true;
        boolean z3 = L.exists() || mk4.M(this.S, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            gx3.q(i).v(this);
            if (this.T) {
                this.M = -1;
            } else {
                this.M = 3;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            gx3.q(i).a(t, null, this);
            xx xxVar = this.Q;
            float f = 0.0f;
            if (xxVar == null || xxVar.b == null) {
                if (mk4.I(i).V(t)) {
                    this.M = 1;
                    Float s = sz5.z().s(t);
                    if (s != null) {
                        f = s.floatValue();
                    }
                } else if (!this.W && this.V && this.T) {
                    this.M = 1;
                } else {
                    this.M = 0;
                }
                radialProgress2.setIcon(getIconForCurrentState(), z2, z);
                radialProgress2.n(false, f);
            } else {
                this.M = -1;
            }
            z2 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z2, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    public View getChannelCell() {
        return this.s;
    }

    public TL_iv.pageBlockVideo getCurrentBlock() {
        return this.P;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override // ex3
    public int getObserverTag() {
        return this.O;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override // ex3
    public final void i(long j, long j2) {
        this.r.n(true, Math.min(1.0f, j / j2));
        if (this.M != 1) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.P != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.A() || imageReceiver.l1 != 1.0f) {
                canvas.drawRect(imageReceiver.T0, o.t1);
            }
            imageReceiver.g(canvas);
            ay ayVar = this.c;
            ev5 ev5Var = this.a;
            int i = 0;
            if (ayVar != null) {
                canvas.save();
                canvas.translate(this.y, this.H);
                o.s(ev5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.H + this.I);
                o.s(ev5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, ev5Var, this.P, getMeasuredHeight());
            super.onDraw(canvas);
            if (imageReceiver.U0) {
                this.r.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(uo6.M0(2131753886, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004d  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        TL_iv.pageBlockVideo pageblockvideo;
        int M;
        int i5;
        int i6;
        int i7;
        dz dzVar;
        boolean z;
        float f;
        int i8;
        int i9;
        int i10;
        Bitmap bitmap;
        boolean z2;
        float f2;
        float f3;
        float f4;
        int i11;
        int size = View.MeasureSpec.getSize(i);
        char c = 2;
        byte b = this.w;
        int i12 = 1;
        if (b == 1) {
            size = ((View) getParent()).getMeasuredWidth();
            i4 = ((View) getParent()).getMeasuredHeight();
        } else {
            if (b != 2) {
                i3 = size;
                i4 = 0;
                int i13 = ((o) this.a).b0;
                pageblockvideo = this.P;
                ImageReceiver imageReceiver = this.e;
                if (pageblockvideo != null) {
                    if (b != 0 || (i11 = pageblockvideo.level) <= 0) {
                        this.y = cn.M(18.0f);
                        M = i3 - cn.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = cn.M(18.0f) + cn.M(i11 * 14);
                        this.y = i5;
                        i6 = k09.C(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Document document = this.S;
                    dz dzVar2 = this.b;
                    if (document != null) {
                        int M2 = cn.M(48.0f);
                        TLRPC.PhotoSize y = mk4.y(this.S.thumbs, 48, false, null, false);
                        if (b == 0) {
                            int size2 = this.S.attributes.size();
                            int i14 = 0;
                            f = 2.0f;
                            while (true) {
                                if (i14 >= size2) {
                                    z2 = false;
                                    break;
                                }
                                char c2 = c;
                                if (this.S.attributes.get(i14) instanceof TLRPC.TL_documentAttributeVideo) {
                                    i4 = (int) ((i6 / r13.w) * r13.h);
                                    z2 = true;
                                    break;
                                } else {
                                    i14++;
                                    c = c2;
                                }
                            }
                            if (y != null) {
                                f2 = y.w;
                                f3 = y.h;
                            } else {
                                f2 = 100.0f;
                                f3 = 100.0f;
                            }
                            if (!z2) {
                                i4 = (int) ((i6 / f2) * f3);
                            }
                            if (this.R instanceof TL_iv.pageBlockCover) {
                                i4 = Math.min(i4, i6);
                                f4 = 100.0f;
                            } else {
                                Point point = cn.q;
                                f4 = 100.0f;
                                int max = (int) ((Math.max(point.x, point.y) - cn.M(56.0f)) * 0.9f);
                                if (i4 > max) {
                                    i6 = (int) ((max / f3) * f2);
                                    i5 += ((i3 - i5) - i6) / 2;
                                    i4 = max;
                                }
                            }
                            if (i4 == 0) {
                                i4 = cn.M(f4);
                            } else if (i4 < M2) {
                                i4 = M2;
                            }
                        } else {
                            f = 2.0f;
                            if (b == 2) {
                                if ((this.a0.l & 2) == 0) {
                                    i6 -= cn.M(2.0f);
                                }
                                if ((this.a0.l & 8) == 0) {
                                    int i15 = i6;
                                    i8 = i4;
                                    i4 -= cn.M(2.0f);
                                    i9 = i5;
                                    i10 = i15;
                                    imageReceiver.L0 = this.S;
                                    imageReceiver.h0(i9, (!this.x || b == 1 || b == 2 || this.P.level > 0) ? 0 : cn.M(8.0f), i10, i4);
                                    if (!this.U) {
                                        if (this.T) {
                                            xx xxVar = this.Q;
                                            if (xxVar == null || (bitmap = xxVar.b) == null) {
                                                this.V = gx3.q(i13).c(4, this.S.size);
                                                mk4.I(i13);
                                                File L = mk4.L(this.S);
                                                mk4.I(i13);
                                                File M3 = mk4.M(this.S, null, true, true);
                                                if (this.V || L.exists() || M3.exists()) {
                                                    imageReceiver.R = null;
                                                    imageReceiver.X(null, null, tz5.b(this.S), "200_200_pframe", tz5.c(y, this.S), "80_80_b", null, this.S.size, null, dzVar2.I, 1);
                                                } else {
                                                    imageReceiver.R = tz5.b(this.S);
                                                    imageReceiver.X(null, null, null, null, tz5.c(y, this.S), "80_80_b", null, this.S.size, null, dzVar2.I, 1);
                                                }
                                            } else {
                                                imageReceiver.R = null;
                                                imageReceiver.e0(bitmap);
                                            }
                                        } else {
                                            imageReceiver.R = null;
                                            imageReceiver.Y(null, null, tz5.c(y, this.S), "80_80_b", null, 0L, null, dzVar2 != null ? dzVar2.I : null, 1);
                                        }
                                    }
                                    imageReceiver.V0 = true;
                                    float f5 = M2;
                                    float f6 = f;
                                    int x = (int) bs1.x(imageReceiver.Q0, f5, f6, imageReceiver.O0);
                                    this.J = x;
                                    int x2 = (int) bs1.x(imageReceiver.R0, f5, f6, imageReceiver.P0);
                                    this.K = x2;
                                    this.r.o(x, x2, x + M2, M2 + x2);
                                    i7 = i8;
                                }
                            }
                        }
                        i9 = i5;
                        i10 = i6;
                        i8 = i4;
                        imageReceiver.L0 = this.S;
                        imageReceiver.h0(i9, (!this.x || b == 1 || b == 2 || this.P.level > 0) ? 0 : cn.M(8.0f), i10, i4);
                        if (!this.U) {
                        }
                        imageReceiver.V0 = true;
                        float f52 = M2;
                        float f62 = f;
                        int x3 = (int) bs1.x(imageReceiver.Q0, f52, f62, imageReceiver.O0);
                        this.J = x3;
                        int x22 = (int) bs1.x(imageReceiver.R0, f52, f62, imageReceiver.P0);
                        this.K = x22;
                        this.r.o(x3, x22, x3 + M2, M2 + x22);
                        i7 = i8;
                    } else {
                        i7 = i4;
                    }
                    int M4 = (int) (imageReceiver.P0 + imageReceiver.R0 + cn.M(8.0f));
                    this.H = M4;
                    if (b == 0) {
                        TL_iv.pageBlockVideo pageblockvideo2 = this.P;
                        ay m = o.m(this.a, this, null, pageblockvideo2.caption.text, M, M4, pageblockvideo2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + cn.M(4.0f);
                            this.I = height;
                            i7 = hd9.v(4.0f, height, i7);
                            ay ayVar = this.c;
                            ayVar.s = this.y;
                            ayVar.w = this.H;
                        }
                        int i16 = i7;
                        TL_iv.pageBlockVideo pageblockvideo3 = this.P;
                        dzVar = dzVar2;
                        ay n = o.n(this.a, this, null, pageblockvideo3.caption.credit, M, 0, pageblockvideo3, (dzVar2 == null || !dzVar2.K) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), 0, this.b);
                        this.d = n;
                        if (n != null) {
                            i7 = this.d.d.getHeight() + cn.M(4.0f) + i16;
                            ay ayVar2 = this.d;
                            ayVar2.s = this.y;
                            ayVar2.w = this.H + this.I;
                        } else {
                            i7 = i16;
                        }
                    } else {
                        dzVar = dzVar2;
                    }
                    if (!this.x && b == 0 && this.P.level <= 0) {
                        i7 += cn.M(8.0f);
                    }
                    if ((this.R instanceof TL_iv.pageBlockCover) && dzVar != null) {
                        ArrayList arrayList = dzVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof TL_iv.pageBlockChannel)) {
                            z = true;
                            i12 = (b != 2 || z) ? i7 : cn.M(8.0f) + i7;
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                }
                dw dwVar = this.s;
                dwVar.measure(i, i2);
                dwVar.setTranslationY(imageReceiver.R0 - cn.M(39.0f));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                layoutParams.leftMargin = (int) imageReceiver.O0;
                layoutParams.topMargin = (int) imageReceiver.P0;
                layoutParams.width = (int) imageReceiver.Q0;
                layoutParams.height = (int) imageReceiver.R0;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
            }
            float f7 = this.a0.f;
            Point point2 = cn.q;
            i4 = (int) Math.ceil(f7 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        int i132 = ((o) this.a).b0;
        pageblockvideo = this.P;
        ImageReceiver imageReceiver2 = this.e;
        if (pageblockvideo != null) {
        }
        dw dwVar2 = this.s;
        dwVar2.measure(i, i2);
        dwVar2.setTranslationY(imageReceiver2.R0 - cn.M(39.0f));
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.leftMargin = (int) imageReceiver2.O0;
        layoutParams2.topMargin = (int) imageReceiver2.P0;
        layoutParams2.width = (int) imageReceiver2.Q0;
        layoutParams2.height = (int) imageReceiver2.R0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r1 <= (cn.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        dw dwVar = this.s;
        int visibility = dwVar.getVisibility();
        dz dzVar = this.b;
        if (visibility != 0 || y <= dwVar.getTranslationY() || y >= dwVar.getTranslationY() + cn.M(39.0f)) {
            if (motionEvent.getAction() == 0 && this.e.G(x, y)) {
                if (this.M != -1) {
                    if (x >= this.J && x <= cn.M(48.0f) + r2) {
                        if (y >= this.K) {
                        }
                    }
                }
                if (this.M != 0) {
                    this.L = true;
                }
                this.N = true;
                invalidate();
            } else if (motionEvent.getAction() == 1) {
                if (this.L) {
                    this.L = false;
                    this.a.b(dzVar, this.P);
                } else if (this.N) {
                    this.N = false;
                    playSoundEffect(0);
                    a();
                    invalidate();
                }
            } else if (motionEvent.getAction() == 3) {
                this.L = false;
            }
            if (!this.L && !this.N) {
                if (!o.i(this.a, this.b, motionEvent, this, this.c, this.y, this.H)) {
                    if (!o.i(this.a, this.b, motionEvent, this, this.d, this.y, this.H + this.I) && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
        } else if (dzVar != null && dzVar.J != null) {
            motionEvent.getAction();
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
