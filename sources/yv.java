// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yv extends FrameLayout implements ss3, kub {
    public int E;
    public boolean F;
    public int G;
    public boolean H;
    public TLRPC.PhotoSize I;
    public String J;
    public TLRPC.PhotoSize K;
    public String L;
    public TLRPC.Photo M;
    public final int N;
    public TL_iv.pageBlockPhoto O;
    public TLObject P;
    public TL_iv.PageBlock Q;
    public boolean R;
    public u97 S;
    public Drawable T;
    public boolean U;
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final av h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public yv(Context context, jo5 jo5Var, zx zxVar, int i) {
        super(context);
        this.a = jo5Var;
        this.b = zxVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        av avVar = new av(context, jo5Var, zxVar, 1);
        this.h = avVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.N = us3.q(((o) jo5Var).Y).k();
        addView(avVar, b1f.c(-2.0f, -1));
        this.n = i;
    }

    private int getIconForCurrentState() {
        int i = this.G;
        if (i == 0) {
            return 2;
        }
        return i == 1 ? 3 : 4;
    }

    @Override // ss3
    public final void C(boolean z) {
        b(false);
    }

    @Override // ss3
    public final void O(String str) {
        this.f.o(true, 1.0f);
        b(true);
    }

    public final void a(TL_iv.pageBlockPhoto pageblockphoto, TLObject tLObject, boolean z, boolean z2) {
        this.Q = null;
        this.O = pageblockphoto;
        this.P = tLObject;
        this.R = z;
        this.r = z2;
        this.h.setVisibility(4);
        if (!TextUtils.isEmpty(this.O.url)) {
            this.T = getResources().getDrawable(R.drawable.msg_instant_link);
        }
        TL_iv.pageBlockPhoto pageblockphoto2 = this.O;
        if (pageblockphoto2 != null) {
            TLRPC.Photo d = yx.d(pageblockphoto2.photo_id, this.P);
            if (d != null) {
                this.I = gf4.x(d.sizes, am.a1(false), false, null, false);
            } else {
                this.I = null;
            }
        } else {
            this.I = null;
        }
        b(false);
        requestLayout();
    }

    public final void b(boolean z) {
        int i = ((o) this.a).Y;
        String s = gf4.s(null, this.I);
        gf4.H(i);
        File L = gf4.L(this.I, null, true, true);
        gf4.H(i);
        File L2 = gf4.L(this.I, null, false, true);
        boolean z2 = L.exists() || (L2 != null && L2.exists());
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            us3.q(i).v(this);
            this.G = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            us3.q(i).a(s, null, this);
            float f = 0.0f;
            if (this.U || gf4.H(i).U(s)) {
                this.G = 1;
                Float s2 = us5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
            } else {
                this.G = 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), true, z);
            radialProgress2.o(false, f);
        }
        invalidate();
    }

    public View getChannelCell() {
        return this.h;
    }

    public TL_iv.pageBlockPhoto getCurrentBlock() {
        return this.O;
    }

    public TLObject getCurrentPage() {
        return this.P;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override // ss3
    public int getObserverTag() {
        return this.N;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        this.f.o(true, Math.min(1.0f, j / j2));
        if (this.G != 1) {
            b(true);
        }
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.I();
        b(false);
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.K();
        us3.q(((o) this.a).Y).v(this);
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.O == null) {
            return;
        }
        ImageReceiver imageReceiver = this.e;
        if (imageReceiver.B() && imageReceiver.i1 == 1.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x(), o.q1);
        }
        imageReceiver.h(canvas2, null);
        if (imageReceiver.R0) {
            this.f.draw(canvas2);
        }
        if (!TextUtils.isEmpty(this.O.url) && !(this.M instanceof o6d)) {
            int measuredWidth = getMeasuredWidth() - am.M(35.0f);
            int M = (int) (imageReceiver.M0 + am.M(11.0f));
            this.T.setBounds(measuredWidth, M, am.M(24.0f) + measuredWidth, am.M(24.0f) + M);
            this.T.draw(canvas2);
        }
        xw xwVar = this.c;
        jo5 jo5Var = this.a;
        int i = 0;
        if (xwVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            o.s(jo5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            o.s(jo5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        o.r(canvas2, jo5Var, this.O, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(jh6.M0(2131753933, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ff  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        TL_iv.pageBlockPhoto pageblockphoto;
        int M;
        int i5;
        int i6;
        int i7;
        zx zxVar;
        boolean z;
        xw xwVar;
        xw xwVar2;
        int i8;
        int i9;
        float f;
        int i10;
        int i11;
        int i12;
        int i13;
        int size = View.MeasureSpec.getSize(i);
        byte b = this.n;
        int i14 = 1;
        if (b == 1) {
            size = ((View) getParent()).getMeasuredWidth();
            i4 = ((View) getParent()).getMeasuredHeight();
        } else {
            if (b != 2) {
                i3 = size;
                i4 = 0;
                pageblockphoto = this.O;
                ImageReceiver imageReceiver = this.e;
                if (pageblockphoto != null) {
                    this.M = yx.d(pageblockphoto.photo_id, this.P);
                    int M2 = am.M(48.0f);
                    if (b != 0 || (i13 = this.O.level) <= 0) {
                        this.s = am.M(18.0f);
                        M = i3 - am.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = am.M(18.0f) + am.M(i13 * 14);
                        this.s = i5;
                        i6 = zr8.D(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Photo photo = this.M;
                    zx zxVar2 = this.b;
                    if (photo == null || (this.I == null && !(photo instanceof o6d))) {
                        i7 = i4;
                    } else {
                        TLRPC.PhotoSize x = gf4.x(photo.sizes, 40, true, null, false);
                        this.K = x;
                        TLRPC.PhotoSize photoSize = this.I;
                        if (photoSize == x) {
                            this.K = null;
                        }
                        TLRPC.Photo photo2 = this.M;
                        if (photo2 instanceof o6d) {
                            o6d o6dVar = (o6d) photo2;
                            i8 = o6dVar.d;
                            i9 = o6dVar.e;
                        } else {
                            int i15 = photoSize.w;
                            int i16 = photoSize.h;
                            i8 = i15;
                            i9 = i16;
                        }
                        if (b == 0) {
                            float f2 = i8;
                            float f3 = i9;
                            i4 = (int) ((i6 / f2) * f3);
                            f = 2.0f;
                            if (this.Q instanceof TL_iv.pageBlockCover) {
                                i4 = Math.min(i4, i6);
                            } else {
                                Point point = am.q;
                                int max = (int) ((Math.max(point.x, point.y) - am.M(56.0f)) * 0.9f);
                                if (i4 > max) {
                                    i6 = (int) ((max / f3) * f2);
                                    i5 += ((i3 - i5) - i6) / 2;
                                    i4 = max;
                                }
                            }
                        } else {
                            f = 2.0f;
                            if (b == 2) {
                                if ((this.S.l & 2) == 0) {
                                    i6 -= am.M(2.0f);
                                }
                                int M3 = (this.S.l & 8) == 0 ? i4 - am.M(2.0f) : i4;
                                if (this.S.j != 0) {
                                    int ceil = (int) Math.ceil((r7 * i3) / 1000.0f);
                                    i6 -= ceil;
                                    i5 += ceil;
                                }
                                int i17 = i6;
                                i10 = i4;
                                i4 = M3;
                                i11 = i5;
                                i12 = i17;
                                imageReceiver.i0(i11, (!this.r || b == 1 || b == 2 || this.O.level > 0) ? 0.0f : am.M(8.0f), i12, i4);
                                if (b != 0) {
                                    this.J = null;
                                } else {
                                    Locale locale = Locale.US;
                                    this.J = ah4.m(i12, i4, "_");
                                }
                                this.L = "80_80_b";
                                o oVar = (o) this.a;
                                this.U = (us3.q(oVar.Y).m() & 1) == 0;
                                if (!this.R) {
                                    TLRPC.Photo photo3 = this.M;
                                    if (photo3 instanceof o6d) {
                                        this.U = true;
                                        imageReceiver.O = null;
                                        p6d.g((o6d) photo3, imageReceiver, new c1(this, (byte) 24));
                                    } else {
                                        gf4.H(oVar.Y);
                                        File L = gf4.L(this.I, null, true, true);
                                        if (this.U || L.exists()) {
                                            imageReceiver.O = null;
                                            imageReceiver.Z(vs5.i(this.I, this.M), this.J, vs5.i(this.K, this.M), this.L, null, this.I.size, null, zxVar2 != null ? zxVar2.F : null, 1);
                                        } else {
                                            imageReceiver.O = vs5.i(this.I, this.M);
                                            imageReceiver.Z(null, this.J, vs5.i(this.K, this.M), this.L, null, this.I.size, null, zxVar2 != null ? zxVar2.F : null, 1);
                                        }
                                    }
                                }
                                float f4 = M2;
                                float f5 = f;
                                int y = (int) kq1.y(imageReceiver.N0, f4, f5, imageReceiver.L0);
                                this.y = y;
                                int y2 = (int) kq1.y(imageReceiver.O0, f4, f5, imageReceiver.M0);
                                this.E = y2;
                                this.f.p(y, y2, y + M2, M2 + y2);
                                i7 = i10;
                            }
                        }
                        i11 = i5;
                        i12 = i6;
                        i10 = i4;
                        imageReceiver.i0(i11, (!this.r || b == 1 || b == 2 || this.O.level > 0) ? 0.0f : am.M(8.0f), i12, i4);
                        if (b != 0) {
                        }
                        this.L = "80_80_b";
                        o oVar2 = (o) this.a;
                        this.U = (us3.q(oVar2.Y).m() & 1) == 0;
                        if (!this.R) {
                        }
                        float f42 = M2;
                        float f52 = f;
                        int y3 = (int) kq1.y(imageReceiver.N0, f42, f52, imageReceiver.L0);
                        this.y = y3;
                        int y22 = (int) kq1.y(imageReceiver.O0, f42, f52, imageReceiver.M0);
                        this.E = y22;
                        this.f.p(y3, y22, y3 + M2, M2 + y22);
                        i7 = i10;
                    }
                    int M4 = (int) (imageReceiver.M0 + imageReceiver.O0 + am.M(8.0f));
                    this.w = M4;
                    if (b == 0) {
                        TL_iv.pageBlockPhoto pageblockphoto2 = this.O;
                        xw m = o.m(this.a, this, null, pageblockphoto2.caption.text, M, M4, pageblockphoto2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + am.M(4.0f);
                            this.x = height;
                            i7 = gp9.w(4.0f, height, i7);
                        }
                        int i18 = i7;
                        TL_iv.pageBlockPhoto pageblockphoto3 = this.O;
                        zxVar = zxVar2;
                        xw n = o.n(this.a, this, null, pageblockphoto3.caption.credit, M, this.w + this.x, pageblockphoto3, (zxVar2 == null || !zxVar2.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
                        this.d = n;
                        i7 = n != null ? this.d.d.getHeight() + am.M(4.0f) + i18 : i18;
                    } else {
                        zxVar = zxVar2;
                    }
                    if (!this.r && b == 0 && this.O.level <= 0) {
                        i7 += am.M(8.0f);
                    }
                    if ((this.Q instanceof TL_iv.pageBlockCover) && zxVar != null) {
                        ArrayList arrayList = zxVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof TL_iv.pageBlockChannel)) {
                            z = true;
                            i14 = (b != 2 || z) ? i7 : am.M(8.0f) + i7;
                            xwVar = this.c;
                            if (xwVar != null) {
                                xwVar.s = this.s;
                                xwVar.w = this.w;
                            }
                            xwVar2 = this.d;
                            if (xwVar2 != null) {
                                xwVar2.s = this.s;
                                xwVar2.w = this.w + this.x;
                            }
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                    xwVar = this.c;
                    if (xwVar != null) {
                    }
                    xwVar2 = this.d;
                    if (xwVar2 != null) {
                    }
                }
                av avVar = this.h;
                avVar.measure(i, i2);
                avVar.setTranslationY(imageReceiver.O0 - am.M(39.0f));
                setMeasuredDimension(i3, i14);
            }
            float f6 = this.S.f;
            Point point2 = am.q;
            i4 = (int) Math.ceil(f6 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        pageblockphoto = this.O;
        ImageReceiver imageReceiver2 = this.e;
        if (pageblockphoto != null) {
        }
        av avVar2 = this.h;
        avVar2.measure(i, i2);
        avVar2.setTranslationY(imageReceiver2.O0 - am.M(39.0f));
        setMeasuredDimension(i3, i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r1 <= (am.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        av avVar = this.h;
        int visibility = avVar.getVisibility();
        zx zxVar = this.b;
        if (visibility != 0 || y <= avVar.getTranslationY() || y >= avVar.getTranslationY() + am.M(39.0f)) {
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.e;
            if (action == 0 && imageReceiver.H(x, y)) {
                if (this.G != -1) {
                    if (x >= this.y && x <= am.M(48.0f) + r2) {
                        if (y >= this.E) {
                        }
                    }
                }
                if (this.G != 0) {
                    this.F = true;
                }
                this.H = true;
                invalidate();
            } else if (motionEvent.getAction() == 1) {
                if (this.F) {
                    this.F = false;
                    this.a.b(zxVar, this.O);
                } else if (this.H) {
                    this.H = false;
                    playSoundEffect(0);
                    if (this.I != null) {
                        int i = this.G;
                        RadialProgress2 radialProgress2 = this.f;
                        if (i == 0) {
                            radialProgress2.o(true, 0.0f);
                            imageReceiver.Z(vs5.i(this.I, this.M), this.J, vs5.i(this.K, this.M), this.L, null, this.I.size, null, this.P, 1);
                            this.G = 1;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (i == 1) {
                            imageReceiver.c();
                            this.G = 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    }
                    invalidate();
                }
            } else if (motionEvent.getAction() == 3) {
                this.F = false;
                this.H = false;
            }
            if (!this.F && !this.H) {
                if (!o.i(this.a, this.b, motionEvent, this, this.c, this.s, this.w)) {
                    if (!o.i(this.a, this.b, motionEvent, this, this.d, this.s, this.w + this.x) && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
        } else if (zxVar != null && zxVar.G != null) {
            motionEvent.getAction();
            return true;
        }
        return true;
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.Q = pageBlock;
        zx zxVar = this.b;
        if (zxVar == null || (pageblockchannel = zxVar.G) == null || !(pageBlock instanceof TL_iv.pageBlockCover)) {
            return;
        }
        av avVar = this.h;
        avVar.setBlock(pageblockchannel);
        avVar.setVisibility(0);
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
