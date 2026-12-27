// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vlb extends FrameLayout implements m28 {
    public volatile boolean H;
    public slb I;
    public float J;
    public boolean K;
    public slb[] L;
    public volatile Bitmap M;
    public int N;
    public Bitmap O;
    public boolean P;
    public final TextView Q;
    public ValueAnimator R;
    public float S;
    public float T;
    public float U;
    public float V;
    public opd W;
    public int a;
    public int a0;
    public final go b;
    public int b0;
    public final go c;
    public boolean c0;
    public final Paint d;
    public tlb d0;
    public final Paint e;
    public final bqd e0;
    public final Paint f;
    public elb f0;
    public String g0;
    public final Paint h;
    public uw3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final vc8 l0;
    public boolean m0;
    public final PathMeasure n;
    public final Matrix n0;
    private Path o0;
    private Path p0;
    public final RectF q0;
    private final Path r;
    public float r0;
    private final Path s;
    public float s0;
    public final ArrayList t0;
    public final Rect u0;
    private final Path w;
    private final Path x;
    public volatile boolean y;

    public vlb(ContextThemeWrapper contextThemeWrapper, bqd bqdVar) {
        super(contextThemeWrapper);
        this.a = -1;
        c93 c93Var = c93.h;
        this.b = new go(0.0f, (View) null, 0L, 420L, c93Var);
        this.c = new go(0.0f, (View) null, 0L, 420L, c93Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        this.n = new PathMeasure();
        this.r = new Path();
        this.s = new Path();
        this.w = new Path();
        this.x = new Path();
        this.J = 2.0f;
        this.i0 = new Matrix();
        this.n0 = new Matrix();
        this.q0 = new RectF();
        this.t0 = new ArrayList();
        this.u0 = new Rect();
        this.e0 = bqdVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(an.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{an.M(5.0f), an.M(10.0f)}, 0.5f));
        paint.setShadowLayer(an.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(q28.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, hyg.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(an.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(an.M(20.0f)));
        float M = an.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(an.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(an.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(an.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        vc8 vc8Var = new vc8(contextThemeWrapper);
        this.l0 = vc8Var;
        vc8Var.setAlpha(0.0f);
        vc8Var.setTranslationX(-an.M(18.0f));
        vc8Var.b(0.33f, 10.0f);
        vc8Var.setBrushWeight(this.J);
        vc8Var.setValueOverride(new d79(this, (byte) 19));
        vc8Var.setTranslationX(-an.M(18.0f));
        vc8Var.setAlpha(0.0f);
        addView(vc8Var, hyg.c(-1.0f, -1));
    }

    public static void d(slb slbVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = slbVar.e().getWidth();
        int height = slbVar.e().getHeight();
        float max = Math.max(width, height) / (pwa.o() == 2 ? 512.0f : 384.0f);
        if ((slbVar.c / 90) % 2 != 0) {
            width = slbVar.e().getHeight();
            height = slbVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (slbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(slbVar.c, slbVar.e().getWidth() / 2.0f, slbVar.d.getHeight() / 2.0f);
            if ((slbVar.c / 90) % 2 != 0) {
                float height2 = (slbVar.e().getHeight() - slbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(slbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(slbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        rlb rlbVar = null;
        rlb rlbVar2 = null;
        int i3 = 0;
        while (true) {
            if (i3 >= height3) {
                break;
            }
            int width2 = i3 / createBitmap.getWidth();
            float f7 = f4;
            int width3 = i3 - (createBitmap.getWidth() * width2);
            int i4 = iArr[i3];
            boolean z = i4 != 0;
            if (i4 == 0) {
                int i5 = i3 - 1;
                boolean z2 = i5 >= 0;
                f = f2;
                int i6 = i3 + 1;
                boolean z3 = i6 < height3;
                if (z2 && iArr[i5] != 0) {
                    rlbVar2 = new rlb(min, width3, width2);
                }
                if (rlbVar == null && z3 && iArr[i6] != 0) {
                    rlbVar = new rlb(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    rlbVar2 = new rlb(min, width3, width2);
                }
                if (rlbVar != null) {
                    arrayList.add(rlbVar);
                }
                if (rlbVar2 != null) {
                    arrayList2.add(rlbVar2);
                }
                rlbVar = null;
                rlbVar2 = null;
            }
            if (z5 && z) {
                rlbVar = new rlb(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        rlb rlbVar3 = null;
        rlb rlbVar4 = null;
        int i7 = 0;
        while (i7 < height3) {
            int height4 = i7 / createBitmap.getHeight();
            float f10 = f3;
            int height5 = i7 - (createBitmap.getHeight() * height4);
            boolean z6 = iArr[(createBitmap.getWidth() * height5) + height4] != 0;
            if (z6) {
                bitmap = createBitmap;
            } else {
                int width4 = (createBitmap.getWidth() * (height5 - 1)) + height4;
                bitmap = createBitmap;
                int width5 = (createBitmap.getWidth() * (height5 + 1)) + height4;
                boolean z7 = width4 >= 0;
                boolean z8 = width5 < height3;
                if (z7 && iArr[width4] != 0) {
                    rlbVar4 = new rlb(min, height4, height5);
                }
                if (rlbVar3 == null && z8 && iArr[width5] != 0) {
                    rlbVar3 = new rlb(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    rlbVar4 = new rlb(min, height4, height5);
                }
                if (rlbVar3 != null) {
                    arrayList3.add(rlbVar3);
                }
                if (rlbVar4 != null) {
                    arrayList4.add(rlbVar4);
                }
                rlbVar3 = null;
                rlbVar4 = null;
            }
            if (z10 && z6) {
                rlbVar3 = new rlb(min, height4, height5);
            }
            i7++;
            f3 = f10;
            createBitmap = bitmap;
        }
        float f11 = f3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Collections.reverse(arrayList2);
        Collections.reverse(arrayList3);
        linkedHashSet2.addAll(arrayList);
        linkedHashSet2.addAll(arrayList2);
        linkedHashSet.addAll(arrayList4);
        linkedHashSet.addAll(arrayList3);
        List k = k(new ArrayList(linkedHashSet));
        List k2 = k(new ArrayList(linkedHashSet2));
        Path path4 = new Path();
        int i8 = 0;
        while (true) {
            ArrayList arrayList5 = (ArrayList) k2;
            if (i8 >= arrayList5.size()) {
                break;
            }
            rlb rlbVar5 = (rlb) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) rlbVar5).x, ((Point) rlbVar5).y);
            } else {
                path4.lineTo(((Point) rlbVar5).x, ((Point) rlbVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = slbVar.l;
                path.reset();
                path2 = slbVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                slbVar.j = f8 * min2;
                slbVar.k = f11 * min2;
                path3 = slbVar.l;
                path3.offset((-slbVar.j) / f9, (-slbVar.k) / f9);
                slbVar.f();
                return;
            }
            rlb rlbVar6 = (rlb) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) rlbVar6).x, ((Point) rlbVar6).y);
            } else {
                path5.lineTo(((Point) rlbVar6).x, ((Point) rlbVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((rlb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            rlb rlbVar = (rlb) arrayList.get(i - 1);
            rlb rlbVar2 = (rlb) arrayList.get(i);
            i++;
            rlb rlbVar3 = (rlb) arrayList.get(i);
            int i2 = ((Point) rlbVar2).x;
            int i3 = ((Point) rlbVar).x;
            int i4 = ((Point) rlbVar3).y;
            int i5 = ((Point) rlbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) rlbVar3).x - i3) * (((Point) rlbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(rlbVar2);
            }
        }
        arrayList2.add((rlb) w50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final tlb tlbVar = this.d0;
        if (tlbVar != null) {
            final int i = aee.w0;
            final byte b = 1;
            tlbVar.o = true;
            if (tlbVar.m != null) {
                i();
                tlbVar.m.a(tlbVar.b, tlbVar.e.document);
                an.i3(new xab((byte) 3), 250L);
                return;
            }
            final byte b2 = 0;
            if (tlbVar.k != null) {
                pgd pgdVar = new pgd();
                pgdVar.sticker = c57.d0(tlbVar.k, tlbVar.c).document;
                pgdVar.new_sticker = tlbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(pgdVar, new RequestDelegate(this) { // from class: nlb
                    public final /* synthetic */ vlb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final vlb vlbVar = this.b;
                                final int i2 = i;
                                final tlb tlbVar2 = tlbVar;
                                an.h3(new Runnable() { // from class: olb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final tlb tlbVar3 = tlbVar2;
                                        int i3 = i2;
                                        final vlb vlbVar2 = vlbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    c57.e0(i3).N1(tL_messages_stickerSet, true);
                                                    if (!c57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                                                        c57.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var = vlbVar2.h0;
                                                    if (uw3Var != null) {
                                                        uw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            tlb tlbVar4 = tlbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            vlb vlbVar3 = vlbVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar4.f.document;
                                                                    String str = tlbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject3, document, str, bool);
                                                                    vlbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject3, tlbVar4.f.document, tlbVar4.l, Boolean.TRUE);
                                                                    vlbVar3.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar4.f.document;
                                                                    String str2 = tlbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject3, document2, str2, bool2);
                                                                    vlbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    vlbVar2.n(tL_error2);
                                                    vlbVar2.i();
                                                }
                                                ow1 ow1Var = tlbVar3.n;
                                                if (ow1Var != null) {
                                                    ow1Var.a(Boolean.valueOf(z));
                                                    tlbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    c57.e0(i3).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    c57.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    uw3 uw3Var2 = vlbVar2.h0;
                                                    if (uw3Var2 != null) {
                                                        uw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            tlb tlbVar4 = tlbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            vlb vlbVar3 = vlbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar4.f.document;
                                                                    String str = tlbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar4.f.document, tlbVar4.l, Boolean.TRUE);
                                                                    vlbVar3.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar4.f.document;
                                                                    String str2 = tlbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    vlbVar2.n(tL_error2);
                                                    vlbVar2.i();
                                                }
                                                ow1 ow1Var2 = tlbVar3.n;
                                                if (ow1Var2 != null) {
                                                    ow1Var2.a(Boolean.valueOf(z3));
                                                    tlbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    c57.e0(i3).N1(tL_messages_stickerSet2, true);
                                                    if (!c57.e0(i3).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        c57.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var3 = vlbVar2.h0;
                                                    if (uw3Var3 != null) {
                                                        uw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            tlb tlbVar4 = tlbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            vlb vlbVar3 = vlbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar4.f.document;
                                                                    String str = tlbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar4.f.document, tlbVar4.l, Boolean.TRUE);
                                                                    vlbVar3.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar4.f.document;
                                                                    String str2 = tlbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    vlbVar2.n(tL_error2);
                                                    vlbVar2.i();
                                                }
                                                ow1 ow1Var3 = tlbVar3.n;
                                                if (ow1Var3 != null) {
                                                    ow1Var3.a(Boolean.valueOf(z2));
                                                    tlbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final vlb vlbVar2 = this.b;
                                final int i3 = i;
                                final tlb tlbVar3 = tlbVar;
                                an.h3(new Runnable() { // from class: olb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final tlb tlbVar32 = tlbVar3;
                                        int i32 = i3;
                                        final vlb vlbVar22 = vlbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var = vlbVar22.h0;
                                                    if (uw3Var != null) {
                                                        uw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            tlb tlbVar4 = tlbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            vlb vlbVar3 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar4.f.document;
                                                                    String str = tlbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar4.f.document, tlbVar4.l, Boolean.TRUE);
                                                                    vlbVar3.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar4.f.document;
                                                                    String str2 = tlbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var = tlbVar32.n;
                                                if (ow1Var != null) {
                                                    ow1Var.a(Boolean.valueOf(z));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uw3 uw3Var2 = vlbVar22.h0;
                                                    if (uw3Var2 != null) {
                                                        uw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            tlb tlbVar4 = tlbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            vlb vlbVar3 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar4.f.document;
                                                                    String str = tlbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar4.f.document, tlbVar4.l, Boolean.TRUE);
                                                                    vlbVar3.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar4.f.document;
                                                                    String str2 = tlbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var2 = tlbVar32.n;
                                                if (ow1Var2 != null) {
                                                    ow1Var2.a(Boolean.valueOf(z3));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var3 = vlbVar22.h0;
                                                    if (uw3Var3 != null) {
                                                        uw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            tlb tlbVar4 = tlbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            vlb vlbVar3 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar4.f.document;
                                                                    String str = tlbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar4.f.document, tlbVar4.l, Boolean.TRUE);
                                                                    vlbVar3.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar4.f.document;
                                                                    String str2 = tlbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var3 = tlbVar32.n;
                                                if (ow1Var3 != null) {
                                                    ow1Var3.a(Boolean.valueOf(z2));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final vlb vlbVar3 = this.b;
                                final int i4 = i;
                                final tlb tlbVar4 = tlbVar;
                                an.h3(new Runnable() { // from class: olb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final tlb tlbVar32 = tlbVar4;
                                        int i32 = i4;
                                        final vlb vlbVar22 = vlbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var = vlbVar22.h0;
                                                    if (uw3Var != null) {
                                                        uw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var = tlbVar32.n;
                                                if (ow1Var != null) {
                                                    ow1Var.a(Boolean.valueOf(z));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uw3 uw3Var2 = vlbVar22.h0;
                                                    if (uw3Var2 != null) {
                                                        uw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var2 = tlbVar32.n;
                                                if (ow1Var2 != null) {
                                                    ow1Var2.a(Boolean.valueOf(z3));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var3 = vlbVar22.h0;
                                                    if (uw3Var3 != null) {
                                                        uw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var3 = tlbVar32.n;
                                                if (ow1Var3 != null) {
                                                    ow1Var3.a(Boolean.valueOf(z2));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            if (tlbVar.d != null) {
                lgd lgdVar = new lgd();
                lgdVar.user_id = new TLRPC.TL_inputUserSelf();
                lgdVar.title = tlbVar.d.toString();
                lgdVar.short_name = "";
                lgdVar.stickers.add(tlbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(lgdVar, new RequestDelegate(this) { // from class: nlb
                    public final /* synthetic */ vlb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final vlb vlbVar = this.b;
                                final int i2 = i;
                                final tlb tlbVar2 = tlbVar;
                                an.h3(new Runnable() { // from class: olb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final tlb tlbVar32 = tlbVar2;
                                        int i32 = i2;
                                        final vlb vlbVar22 = vlbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var = vlbVar22.h0;
                                                    if (uw3Var != null) {
                                                        uw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var = tlbVar32.n;
                                                if (ow1Var != null) {
                                                    ow1Var.a(Boolean.valueOf(z));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uw3 uw3Var2 = vlbVar22.h0;
                                                    if (uw3Var2 != null) {
                                                        uw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var2 = tlbVar32.n;
                                                if (ow1Var2 != null) {
                                                    ow1Var2.a(Boolean.valueOf(z3));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var3 = vlbVar22.h0;
                                                    if (uw3Var3 != null) {
                                                        uw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var3 = tlbVar32.n;
                                                if (ow1Var3 != null) {
                                                    ow1Var3.a(Boolean.valueOf(z2));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final vlb vlbVar2 = this.b;
                                final int i3 = i;
                                final tlb tlbVar3 = tlbVar;
                                an.h3(new Runnable() { // from class: olb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final tlb tlbVar32 = tlbVar3;
                                        int i32 = i3;
                                        final vlb vlbVar22 = vlbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var = vlbVar22.h0;
                                                    if (uw3Var != null) {
                                                        uw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var = tlbVar32.n;
                                                if (ow1Var != null) {
                                                    ow1Var.a(Boolean.valueOf(z));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uw3 uw3Var2 = vlbVar22.h0;
                                                    if (uw3Var2 != null) {
                                                        uw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var2 = tlbVar32.n;
                                                if (ow1Var2 != null) {
                                                    ow1Var2.a(Boolean.valueOf(z3));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var3 = vlbVar22.h0;
                                                    if (uw3Var3 != null) {
                                                        uw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var3 = tlbVar32.n;
                                                if (ow1Var3 != null) {
                                                    ow1Var3.a(Boolean.valueOf(z2));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final vlb vlbVar3 = this.b;
                                final int i4 = i;
                                final tlb tlbVar4 = tlbVar;
                                an.h3(new Runnable() { // from class: olb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final tlb tlbVar32 = tlbVar4;
                                        int i32 = i4;
                                        final vlb vlbVar22 = vlbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var = vlbVar22.h0;
                                                    if (uw3Var != null) {
                                                        uw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var = tlbVar32.n;
                                                if (ow1Var != null) {
                                                    ow1Var.a(Boolean.valueOf(z));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uw3 uw3Var2 = vlbVar22.h0;
                                                    if (uw3Var2 != null) {
                                                        uw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var2 = tlbVar32.n;
                                                if (ow1Var2 != null) {
                                                    ow1Var2.a(Boolean.valueOf(z3));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uw3 uw3Var3 = vlbVar22.h0;
                                                    if (uw3Var3 != null) {
                                                        uw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: plb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            tlb tlbVar42 = tlbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            vlb vlbVar32 = vlbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    q28 f = q28.f(aee.w0);
                                                                    TLRPC.Document document = tlbVar42.f.document;
                                                                    String str = tlbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                    vlbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                    vlbVar32.i();
                                                                    break;
                                                                default:
                                                                    q28 f2 = q28.f(aee.w0);
                                                                    TLRPC.Document document2 = tlbVar42.f.document;
                                                                    String str2 = tlbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    vlbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    vlbVar22.n(tL_error2);
                                                    vlbVar22.i();
                                                }
                                                ow1 ow1Var3 = tlbVar32.n;
                                                if (ow1Var3 != null) {
                                                    ow1Var3.a(Boolean.valueOf(z2));
                                                    tlbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            if (tlbVar.h) {
                i();
                q28.f(i).m(q28.y3, Boolean.FALSE);
                an.i3(new ubb(tlbVar, (byte) 15), 350L);
                ow1 ow1Var = tlbVar.n;
                if (ow1Var != null) {
                    ow1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (tlbVar.i == 0) {
                if (tlbVar.j != null) {
                    igd igdVar = new igd();
                    igdVar.stickerset = c57.c0(tlbVar.j);
                    igdVar.sticker = tlbVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(igdVar, new RequestDelegate(this) { // from class: nlb
                        public final /* synthetic */ vlb b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final vlb vlbVar = this.b;
                                    final int i2 = i;
                                    final tlb tlbVar2 = tlbVar;
                                    an.h3(new Runnable() { // from class: olb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final tlb tlbVar32 = tlbVar2;
                                            int i32 = i2;
                                            final vlb vlbVar22 = vlbVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        uw3 uw3Var = vlbVar22.h0;
                                                        if (uw3Var != null) {
                                                            uw3Var.setProgress(1.0f);
                                                        }
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var2 = tlbVar32.n;
                                                    if (ow1Var2 != null) {
                                                        ow1Var2.a(Boolean.valueOf(z));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        uw3 uw3Var2 = vlbVar22.h0;
                                                        if (uw3Var2 != null) {
                                                            uw3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var22 = tlbVar32.n;
                                                    if (ow1Var22 != null) {
                                                        ow1Var22.a(Boolean.valueOf(z3));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        uw3 uw3Var3 = vlbVar22.h0;
                                                        if (uw3Var3 != null) {
                                                            uw3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var3 = tlbVar32.n;
                                                    if (ow1Var3 != null) {
                                                        ow1Var3.a(Boolean.valueOf(z2));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final vlb vlbVar2 = this.b;
                                    final int i3 = i;
                                    final tlb tlbVar3 = tlbVar;
                                    an.h3(new Runnable() { // from class: olb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final tlb tlbVar32 = tlbVar3;
                                            int i32 = i3;
                                            final vlb vlbVar22 = vlbVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        uw3 uw3Var = vlbVar22.h0;
                                                        if (uw3Var != null) {
                                                            uw3Var.setProgress(1.0f);
                                                        }
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var2 = tlbVar32.n;
                                                    if (ow1Var2 != null) {
                                                        ow1Var2.a(Boolean.valueOf(z));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        uw3 uw3Var2 = vlbVar22.h0;
                                                        if (uw3Var2 != null) {
                                                            uw3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var22 = tlbVar32.n;
                                                    if (ow1Var22 != null) {
                                                        ow1Var22.a(Boolean.valueOf(z3));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        uw3 uw3Var3 = vlbVar22.h0;
                                                        if (uw3Var3 != null) {
                                                            uw3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var3 = tlbVar32.n;
                                                    if (ow1Var3 != null) {
                                                        ow1Var3.a(Boolean.valueOf(z2));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final vlb vlbVar3 = this.b;
                                    final int i4 = i;
                                    final tlb tlbVar4 = tlbVar;
                                    an.h3(new Runnable() { // from class: olb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final tlb tlbVar32 = tlbVar4;
                                            int i32 = i4;
                                            final vlb vlbVar22 = vlbVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        c57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!c57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            c57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        uw3 uw3Var = vlbVar22.h0;
                                                        if (uw3Var != null) {
                                                            uw3Var.setProgress(1.0f);
                                                        }
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var2 = tlbVar32.n;
                                                    if (ow1Var2 != null) {
                                                        ow1Var2.a(Boolean.valueOf(z));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        c57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        c57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        uw3 uw3Var2 = vlbVar22.h0;
                                                        if (uw3Var2 != null) {
                                                            uw3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var22 = tlbVar32.n;
                                                    if (ow1Var22 != null) {
                                                        ow1Var22.a(Boolean.valueOf(z3));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        c57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!c57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            c57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        uw3 uw3Var3 = vlbVar22.h0;
                                                        if (uw3Var3 != null) {
                                                            uw3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        an.i3(new Runnable() { // from class: plb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                tlb tlbVar42 = tlbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                vlb vlbVar32 = vlbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        q28 f = q28.f(aee.w0);
                                                                        TLRPC.Document document = tlbVar42.f.document;
                                                                        String str = tlbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(q28.y3, bool, tLObject32, document, str, bool);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        q28.f(aee.w0).m(q28.y3, Boolean.FALSE, tLObject32, tlbVar42.f.document, tlbVar42.l, Boolean.TRUE);
                                                                        vlbVar32.i();
                                                                        break;
                                                                    default:
                                                                        q28 f2 = q28.f(aee.w0);
                                                                        TLRPC.Document document2 = tlbVar42.f.document;
                                                                        String str2 = tlbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(q28.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        vlbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        vlbVar22.n(tL_error2);
                                                        vlbVar22.i();
                                                    }
                                                    ow1 ow1Var3 = tlbVar32.n;
                                                    if (ow1Var3 != null) {
                                                        ow1Var3.a(Boolean.valueOf(z2));
                                                        tlbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            xoa.B(i).t0(tlbVar.f.document, null, tlbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            uw3 uw3Var = this.h0;
            if (uw3Var != null) {
                uw3Var.setProgress(1.0f);
            }
            an.i3(new jr7(this, i, (byte) 25), 450L);
            ow1 ow1Var2 = tlbVar.n;
            if (ow1Var2 != null) {
                ow1Var2.a(Boolean.TRUE);
                tlbVar.n = null;
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        this.M = null;
        if (this.L != null) {
            int i = 0;
            while (true) {
                slb[] slbVarArr = this.L;
                if (i >= slbVarArr.length) {
                    break;
                }
                slb slbVar = slbVarArr[i];
                if (slbVar != null) {
                    slbVar.h();
                }
                i++;
            }
            this.L = null;
        }
        this.H = false;
        this.y = false;
        this.P = false;
        this.Q.setAlpha(0.0f);
        this.Q.setScaleX(0.3f);
        this.Q.setScaleY(0.3f);
        tlb tlbVar = this.d0;
        if (tlbVar != null) {
            if (!tlbVar.o) {
                tlbVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tlb tlbVar;
        if (i == q28.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            tlb tlbVar2 = this.d0;
            if (tlbVar2 == null || !str.equalsIgnoreCase(tlbVar2.b)) {
                return;
            }
            tlb tlbVar3 = this.d0;
            tlbVar3.g = inputFile;
            dbd dbdVar = new dbd();
            dbdVar.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            dbdVar.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = tlbVar3.g;
            if (tlbVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = tlbVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            dbdVar.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(aee.w0).sendRequest(dbdVar, new z2b(this, tlbVar3, (byte) 8), 2);
            return;
        }
        if (i == q28.Y1) {
            String str2 = (String) objArr[0];
            tlb tlbVar4 = this.d0;
            if (tlbVar4 == null || !str2.equalsIgnoreCase(tlbVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                tlb tlbVar5 = this.d0;
                tlbVar5.u = Utilities.i(longValue / longValue2, 1.0f, tlbVar5.u);
                uw3 uw3Var = this.h0;
                if (uw3Var != null) {
                    uw3Var.setProgress(this.d0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.X1) {
            String str3 = (String) objArr[0];
            tlb tlbVar6 = this.d0;
            if (tlbVar6 == null || !str3.equalsIgnoreCase(tlbVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == q28.c2) {
            tlb tlbVar7 = this.d0;
            if (tlbVar7 == null || objArr[0] != tlbVar7.r) {
                return;
            }
            gk4.I(aee.w0).k0(false, 67108864, this.d0.b, true);
            return;
        }
        if (i != q28.d2) {
            if (i == q28.e2 && (tlbVar = this.d0) != null && objArr[0] == tlbVar.r) {
                i();
                return;
            }
            return;
        }
        tlb tlbVar8 = this.d0;
        if (tlbVar8 == null || objArr[0] != tlbVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.d0.r.r0.Y = true;
        gk4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
        tlb tlbVar9 = this.d0;
        tlbVar9.t = Math.max(tlbVar9.t, floatValue);
        uw3 uw3Var2 = this.h0;
        if (uw3Var2 != null) {
            uw3Var2.setProgress(this.d0.b());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.w, this.e);
        canvas.drawPath(this.x, this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r6.getAction() == 1) goto L15;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        this.r0 = motionEvent.getX();
        float y = motionEvent.getY();
        this.s0 = y;
        if (this.L != null && this.R != null) {
            slb j = j(this.r0, y);
            int i = 0;
            while (true) {
                slb[] slbVarArr = this.L;
                if (i >= slbVarArr.length) {
                    break;
                }
                if (slbVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.L[i].b) {
                    an.c4(this);
                }
                this.L[i].b = z;
                i++;
            }
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final Bitmap e(int i, int i2, Bitmap bitmap, boolean z) {
        Bitmap sourceBitmap = getSourceBitmap();
        if (bitmap == null || bitmap.isRecycled() || sourceBitmap == null) {
            return null;
        }
        Paint paint = new Paint(3);
        int width = sourceBitmap.getWidth();
        int height = sourceBitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
        Canvas canvas = new Canvas(createBitmap);
        if (z) {
            canvas.scale(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
            canvas.drawBitmap(bitmap, i, i2, paint);
        } else {
            canvas.drawBitmap(bitmap, i, i2, paint);
        }
        Utilities.stackBlurBitmap(createBitmap, 5);
        Bitmap createBitmap2 = Bitmap.createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), config);
        Canvas canvas2 = new Canvas(createBitmap2);
        canvas2.drawBitmap(sourceBitmap, 0.0f, 0.0f, paint);
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
        createBitmap.recycle();
        return createBitmap2;
    }

    public final Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        slb slbVar = this.I;
        if (slbVar != null) {
            this.O = bitmap;
            if (slbVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                slb slbVar2 = this.I;
                if (slbVar2.c == 0) {
                    canvas.drawBitmap(slbVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                slb slbVar3 = this.I;
                matrix.postRotate(slbVar3.c, slbVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
                if ((this.I.c / 90) % 2 != 0) {
                    float height = (r4.e().getHeight() - this.I.e().getWidth()) / 2.0f;
                    matrix.postTranslate(height, -height);
                }
                matrix.postScale(bitmap.getWidth() / this.I.d().getHeight(), bitmap.getHeight() / this.I.d().getWidth());
                canvas.drawBitmap(this.I.d(), matrix, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.f(false, 0.0f);
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.Q;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(c93.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        slb slbVar;
        if (!this.P || (slbVar = this.I) == null) {
            return null;
        }
        return slbVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public opd getThanosEffect() {
        if (!opd.c()) {
            return null;
        }
        if (this.W == null) {
            opd opdVar = new opd(getContext(), new llb(this, (byte) 0));
            this.W = opdVar;
            addView(opdVar, hyg.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        go goVar = this.c;
        goVar.a = viewGroup;
        boolean z3 = this.m0;
        if (z3 || goVar.c > 0.0f) {
            float e = viewGroup == null ? 1.0f : goVar.e(z3 && !z2);
            slb[] slbVarArr = this.L;
            if (slbVarArr != null) {
                for (slb slbVar : slbVarArr) {
                    if (slbVar != null && slbVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            slbVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        uw3 uw3Var = this.h0;
        if (uw3Var != null) {
            uw3Var.a();
            this.h0 = null;
        }
    }

    public final slb j(float f, float f2) {
        int width;
        int height;
        if (this.M == null) {
            return null;
        }
        int i = 0;
        while (true) {
            slb[] slbVarArr = this.L;
            if (i >= slbVarArr.length) {
                return null;
            }
            slb slbVar = slbVarArr[i];
            if (slbVar != null) {
                int i2 = (slbVar.c / 90) % 2;
                Bitmap bitmap = this.M;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.M.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.M.getHeight();
                }
                RectF rectF = an.P;
                RectF rectF2 = this.L[i].i;
                float f3 = width;
                float f4 = rectF2.left / f3;
                float f5 = this.j0;
                float f6 = height;
                float f7 = rectF2.top / f6;
                float f8 = this.k0;
                rectF.set(f4 * f5, f7 * f8, (rectF2.right / f3) * f5, (rectF2.bottom / f6) * f8);
                this.i0.mapRect(rectF);
                if (rectF.contains(f, f2)) {
                    return slbVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        slb[] slbVarArr = this.L;
        if (slbVarArr != null) {
            for (slb slbVar : slbVarArr) {
                if (slbVar != null && (bitmap = slbVar.e) != null) {
                    bitmap.recycle();
                    slbVar.e = null;
                    Bitmap bitmap2 = slbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        slbVar.g = null;
                    }
                    d(slbVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, wp8 wp8Var) {
        uv7 uv7Var;
        int i4 = i2 <= 0 ? an.q.x : i2;
        int i5 = i3 <= 0 ? an.q.y : i3;
        this.a0 = i4;
        this.b0 = i5;
        if (this.H || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.M = bitmap;
        this.N = i;
        this.g0 = null;
        e91 e91Var = new e91((Object) this, i, (Object) wp8Var, (byte) 6);
        this.y = true;
        a30 a30Var = new a30();
        a30Var.b = true;
        a30Var.c = true;
        txf a = b6h.a(new zwb(a30Var));
        if (w94.l(getContext()).i()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.M;
            ulb ulbVar = new ulb();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            ulbVar.e = min;
            ulbVar.d = min;
            ulbVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(ulbVar.a).drawRect(0.0f, 0.0f, ulbVar.d, ulbVar.e, fqd.zm);
            ulbVar.b = (bitmap2.getWidth() - ulbVar.d) / 2;
            ulbVar.c = (bitmap2.getHeight() - ulbVar.e) / 2;
            arrayList.add(ulbVar);
            e91Var.a(arrayList);
            return;
        }
        n26 a2 = n26.a(i, bitmap);
        a.d(a2).addOnSuccessListener(new vja(e91Var, (byte) 18)).addOnFailureListener(new yh(this, bitmap, i, wp8Var, e91Var));
        if (this.g0 == null) {
            oy5 oy5Var = oy5.b;
            t2h.i(oy5Var, "options cannot be null");
            synchronized (uv7.class) {
                uv7Var = (uv7) nt7.c().a(uv7.class);
            }
            kd9 kd9Var = (kd9) uv7Var.a.get(oy5.class);
            t2h.h(kd9Var);
            sxf sxfVar = (sxf) kd9Var.get();
            sxfVar.getClass();
            eeh eehVar = sxfVar.c;
            dr drVar = new dr();
            drVar.c = y2h.b;
            vsf.a(1, new bg1(eehVar, new rz(drVar, 1), j3h.c, eehVar.b(), (byte) 4));
            new ny5((uv6) sxfVar.a.c(oy5Var), (Executor) sxfVar.b.a.get(), new hg4("vision.ica", 1L)).d(a2).addOnSuccessListener(new vja(this, (byte) 19)).addOnFailureListener(new pfa((byte) 23));
        }
        ArrayList arrayList2 = c57.e0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            o24.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new w51((FrameLayout) getParent(), this.e0).t(tL_error.text, null).j();
    }

    public final void o() {
        Path path = this.o0;
        if (path == null) {
            this.o0 = new Path();
        } else {
            path.rewind();
        }
        if (this.p0 == null) {
            this.p0 = new Path();
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.a).b(this, q28.W1);
        q28.f(this.a).b(this, q28.Y1);
        q28.f(this.a).b(this, q28.X1);
        q28.f(this.a).b(this, q28.e2);
        q28.f(this.a).b(this, q28.c2);
        q28.f(this.a).b(this, q28.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            q28.f(i).n(this, q28.W1);
            q28.f(this.a).n(this, q28.Y1);
            q28.f(this.a).n(this, q28.X1);
            q28.f(this.a).n(this, q28.e2);
            q28.f(this.a).n(this, q28.c2);
            q28.f(this.a).n(this, q28.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = an.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = an.P;
        float f3 = measuredWidth + M;
        rectF.set(M, M, f3, f3);
        rectF.offset(0.0f, (measuredHeight - rectF.height()) / 2.0f);
        this.s.rewind();
        Path path = this.s;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2, f2, direction);
        this.r.rewind();
        this.r.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), direction);
        this.w.reset();
        this.w.op(this.r, this.s, Path.Op.DIFFERENCE);
        this.x.rewind();
        rectF.inset(an.M(-1.0f), an.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + an.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, an.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final die dieVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ow1 ow1Var, final d dVar) {
        an.i3(new Runnable() { // from class: qlb
            @Override // java.lang.Runnable
            public final void run() {
                tlb tlbVar;
                vlb vlbVar = vlb.this;
                ow1 ow1Var2 = ow1Var;
                boolean z2 = ow1Var2 == null || (tlbVar = vlbVar.d0) == null || !tlbVar.o;
                if (z2) {
                    tlb tlbVar2 = vlbVar.d0;
                    if (tlbVar2 != null) {
                        tlbVar2.a();
                    }
                    tlb tlbVar3 = new tlb();
                    tlbVar3.p = new ArrayList();
                    tlbVar3.q = new ArrayList();
                    tlbVar3.t = 0.0f;
                    tlbVar3.u = 0.0f;
                    vlbVar.d0 = tlbVar3;
                }
                tlb tlbVar4 = vlbVar.d0;
                tlbVar4.c = str2;
                String str4 = str;
                tlbVar4.b = str4;
                tlbVar4.a = str4;
                tlbVar4.d = charSequence;
                tlbVar4.h = z;
                tlbVar4.i = j;
                tlbVar4.j = stickerSet;
                tlbVar4.k = document;
                die dieVar2 = dieVar;
                tlbVar4.s = dieVar2;
                tlbVar4.l = str3;
                tlbVar4.n = ow1Var2;
                tlbVar4.m = dVar;
                ArrayList arrayList = tlbVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    tlbVar4.p.add(new File(tlbVar4.b));
                }
                if (!TextUtils.isEmpty(tlbVar4.a) && !TextUtils.equals(tlbVar4.a, tlbVar4.b)) {
                    arrayList.add(new File(tlbVar4.a));
                }
                if (!TextUtils.isEmpty(tlbVar4.l)) {
                    arrayList.add(new File(tlbVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        tlb tlbVar5 = vlbVar.d0;
                        tlbVar5.e = c57.d0(document3, tlbVar5.c);
                        vlbVar.d0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = vlbVar.d0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        vlbVar.b();
                    } else if (dieVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        tlb tlbVar6 = vlbVar.d0;
                        String absolutePath = vqb.w(aee.w0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        tlbVar6.b = absolutePath;
                        vlbVar.d0.r = new hh7(aee.w0, tL_message, null, false, false);
                        vlbVar.d0.r.r0 = dieVar2;
                        MediaController.x().e0(vlbVar.d0.r, false, false, false);
                    } else {
                        gk4.I(vlbVar.a).k0(false, 67108864, str4, true);
                    }
                } else {
                    vlbVar.b();
                }
                if (ow1Var2 == null) {
                    uw3 uw3Var = vlbVar.h0;
                    if (uw3Var == null) {
                        uw3Var = new uw3(vlbVar.getContext(), oo6.M0(2131746485, null));
                        vlbVar.h0 = uw3Var;
                    }
                    uw3Var.setOnCancelListener(new llb(vlbVar, (byte) 1));
                    if (vlbVar.h0.getParent() == null) {
                        vlbVar.addView(vlbVar.h0, hyg.e(-1, -1, 17));
                    }
                    uw3 uw3Var2 = vlbVar.h0;
                    uw3Var2.I = true;
                    uw3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = q28.d2;
            int i4 = q28.c2;
            int i5 = q28.e2;
            int i6 = q28.X1;
            int i7 = q28.Y1;
            int i8 = q28.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                q28.f(this.a).n(this, i8);
                q28.f(this.a).n(this, i7);
                q28.f(this.a).n(this, i6);
                q28.f(this.a).n(this, i5);
                q28.f(this.a).n(this, i4);
                q28.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            q28.f(this.a).b(this, i8);
            q28.f(this.a).b(this, i7);
            q28.f(this.a).b(this, i6);
            q28.f(this.a).b(this, i5);
            q28.f(this.a).b(this, i4);
            q28.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            this.l0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : an.M(-18.0f)).setInterpolator(c93.h).setDuration(320L).start();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.t0;
                arrayList.clear();
                if (this.m0) {
                    Rect rect = this.u0;
                    arrayList.add(rect);
                    int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, an.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
                }
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    public void setOutlineWidth(float f) {
        this.J = f;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public void setStickerCutOutBtn(elb elbVar) {
        this.f0 = elbVar;
    }
}
