// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class we9 {
    public static we9 B;
    public static we9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final ue9 b;
    public final ue9 c;
    public final ue9 d;
    public final FrameLayout e;
    public final we9 f;
    public float g;
    public float h;
    public final te9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final af9 p;
    public float q;
    public float r;
    public boolean s;
    public final le9 t;
    public boolean u;
    public final View v;
    public boolean w;
    public long y;
    public boolean z;
    public final int[] j = new int[2];
    public final ArrayList x = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0203  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v86 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public we9(Context context, e eVar, ne9 ne9Var, View view, View view2, float f, float f2, af9 af9Var, int i, int i2, boolean z) {
        dc7 dc7Var;
        Context context2;
        e eVar2;
        View view3;
        ye9 ye9Var;
        long j;
        dc7 dc7Var2;
        ne9 ne9Var2;
        View view4;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int round;
        int i3;
        int i4;
        FrameLayout frameLayout;
        ue9 ue9Var;
        ue9 ue9Var2;
        lsb lsbVar;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String o;
        int i6;
        int i7;
        yv1 yv1Var;
        int i8;
        iic iicVar;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof pd2;
        if (z2) {
            dc7Var = ((pd2) view).getMessageObject();
            this.n = dc7Var.j1();
            this.o = dc7Var.h1();
        } else if (view instanceof pm1) {
            dc7Var = ((pm1) view).getMessageObject();
            this.n = dc7Var.j1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            dc7Var = null;
        }
        this.p = af9Var;
        this.a = i2;
        this.v = view;
        ye9 k = z2 ? ((pd2) view).R.k(af9Var) : view instanceof pm1 ? ((pm1) view).d0.k(af9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            ye9Var = k;
            j = 0;
            dc7Var2 = dc7Var;
            ne9Var2 = ne9Var;
            eVar2 = eVar;
            we9 we9Var = new we9(context, eVar2, ne9Var2, view, view3, f, f2, af9Var, i, 1, true);
            context2 = context;
            this.f = we9Var;
            C = we9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            ye9Var = k;
            j = 0;
            dc7Var2 = dc7Var;
            ne9Var2 = ne9Var;
        }
        yv1 yv1Var2 = eVar2 instanceof yv1 ? (yv1) eVar2 : null;
        if (ne9Var2 != null) {
            le8 le8Var = ne9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= le8Var.getChildCount()) {
                    break;
                }
                if ((le8Var.getChildAt(i9) instanceof le9) && ((le9) le8Var.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (le9) le8Var.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<cic> arrayList = (dc7Var2 == null || (iicVar = dc7Var2.k.reactions) == null) ? null : iicVar.recent_reactions;
            if (arrayList != null && yv1Var2 != null && yv1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        sd0 sd0Var = new sd0((ule) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long G1 = dc7.G1(arrayList.get(i11).peer_id);
                        if (G1 < j) {
                            bxb O0 = mk7.w1(i).O0(Long.valueOf(-G1));
                            if (O0 != null) {
                                sd0Var.o(O0);
                                imageReceiver.S(O0, sd0Var, null);
                                ve9 ve9Var = new ve9();
                                ve9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                ve9Var.e = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                ve9Var.h = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                ve9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                ve9Var.b = (int) h50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        yv1 yv1Var3 = yv1Var2;
                                        float d = zt6.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = zt6.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((ve9) this.x.get(i13)).f - d;
                                            float f16 = ((ve9) this.x.get(i13)).g - d2;
                                            float f17 = (f16 * f16) + (f15 * f15);
                                            if (f17 < f14) {
                                                f14 = f17;
                                            }
                                        }
                                        if (f14 > f13) {
                                            f12 = d2;
                                            f11 = d;
                                            f13 = f14;
                                        }
                                        i12++;
                                        yv1Var2 = yv1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    yv1Var = yv1Var2;
                                    ve9Var.f = f11;
                                    ve9Var.g = f12;
                                } else {
                                    ve9Var.f = zt6.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    ve9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    yv1Var = yv1Var2;
                                }
                                this.x.add(ve9Var);
                            }
                            yv1Var = yv1Var2;
                        } else {
                            k2d b2 = mk7.w1(i).b2(Long.valueOf(G1));
                            if (b2 != null) {
                                sd0Var.p(b2);
                                imageReceiver.S(b2, sd0Var, null);
                                ve9 ve9Var2 = new ve9();
                                ve9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                ve9Var2.e = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                ve9Var2.h = h50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                ve9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                ve9Var2.b = (int) h50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(ve9Var2);
                            }
                            yv1Var = yv1Var2;
                        }
                    } else {
                        yv1Var = yv1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    yv1Var2 = yv1Var;
                }
            }
        }
        yv1 yv1Var4 = yv1Var2;
        int i14 = i10;
        le9 le9Var = this.t;
        boolean z3 = (le9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (le9Var != null) {
                le9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (ye9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = ye9Var.B;
                    f6 = f18 + (imageReceiver2 == null ? 0.0f : imageReceiver2.O0);
                    f7 = r3[i14] + (imageReceiver2 == null ? 0.0f : imageReceiver2.P0);
                    if (imageReceiver2 != null) {
                        f3 = imageReceiver2.R0;
                    }
                } else {
                    view4 = view;
                    if (view4 != null) {
                        ((View) view4.getParent()).getLocationInWindow(this.j);
                        int[] iArr = this.j;
                        f6 = iArr[0] + f;
                        f7 = iArr[i14] + f2 + (view4 instanceof pd2 ? ((pd2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = nm.M((z && apa.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / nm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = nm.M(350.0f);
                Point point = nm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(nm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / nm.p);
                i3 = round2;
            } else if (z) {
                int M3 = nm.M(apa.j() ? 240.0f : 140.0f);
                round = apa.j() ? (int) ((nm.M(80.0f) * 2.0f) / nm.p) : e();
                i3 = M3;
            } else {
                i3 = nm.M(80.0f);
                round = e();
            }
            float f19 = f3;
            i4 = i3 >> 1;
            int i15 = round >> 1;
            float f20 = f19 / i4;
            this.g = 0.0f;
            this.h = 0.0f;
            frameLayout = new FrameLayout(context2);
            this.e = frameLayout;
            int i16 = i3;
            int i17 = round;
            View view5 = view4;
            dc7 dc7Var3 = dc7Var2;
            te9 te9Var = new te9(this, context2, eVar, view5, z, dc7Var3, yv1Var4, i4, i2, z3, f20, f4, f5, af9Var);
            this.i = te9Var;
            ue9 ue9Var3 = new ue9(this, context2);
            this.b = ue9Var3;
            ue9Var = new ue9(this, context2);
            this.c = ue9Var;
            ue9Var2 = new ue9(this, context2);
            this.d = ue9Var2;
            lsbVar = af9Var.f == null ? (lsb) zz6.e0(i).r.get(this.p.f) : null;
            if (lsbVar == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && tuh.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = lsbVar.around_animation;
                            o = a();
                        } else {
                            document = lsbVar.effect_animation;
                            o = sh4.o(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = ue9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = mob.k(sb, this.n, "_");
                        ue9Var3.i(au5.b(document), o, null, null, 0, null);
                        ue9Var3.getImageReceiver().L(0);
                        ue9Var3.getImageReceiver().x0 = false;
                    }
                    if (ue9Var3.getImageReceiver().x() != null) {
                        ue9Var3.getImageReceiver().x().J(0, false, false);
                        ue9Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? lsbVar.select_animation : lsbVar.appear_animation;
                    ImageReceiver imageReceiver4 = ue9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = mob.k(sb2, this.n, "_");
                    ue9Var.i(au5.b(document2), sh4.o(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = lsbVar.activate_animation;
                    ImageReceiver imageReceiver5 = ue9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = mob.k(sb3, this.n, "_");
                    ue9Var.i(au5.b(document3), sh4.o(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (af9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    cn cnVar = new cn(1, i, af9Var.g);
                    cnVar.o(ue9Var);
                    ue9Var.L = cnVar;
                    if (ue9Var.N) {
                        cnVar.b(ue9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        cn cnVar2 = new cn(2, i, af9Var.g);
                        cnVar2.o(ue9Var);
                        ue9Var.L = cnVar2;
                        if (ue9Var.N) {
                            cnVar2.b(ue9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    cn cnVar3 = new cn(2, i, af9Var.g);
                    cnVar3.setColorFilter(new PorterDuffColorFilter(dc7Var3 != null ? yle.u0(dc7Var3.f6() ? dc7Var3.c4() ? yle.Dc : yle.lk : dc7Var3.c4() ? yle.pk : yle.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    ue9Var3.M = en.a(cnVar3, z4, !z4);
                    r6 = 0;
                    te9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            ue9Var.getImageReceiver().L(r6);
            ue9Var.getImageReceiver().x0 = r6;
            if (ue9Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    ue9Var.getImageReceiver().x().J(ue9Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    ue9Var.getImageReceiver().x().J(r6, r6, r6);
                    ue9Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(ue9Var);
            ue9Var.getLayoutParams().width = i4;
            ue9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) ue9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) ue9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (lsbVar != null) {
                    ue9Var2.getImageReceiver().b0(au5.b(lsbVar.center_icon), "40_40_lastreactframe", null, "webp", lsbVar, 1);
                }
                frameLayout.addView(ue9Var2);
                ue9Var2.getLayoutParams().width = i4;
                ue9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) ue9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) ue9Var2.getLayoutParams()).leftMargin = i6;
            }
            te9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            te9Var.addView(ue9Var3);
            ue9Var3.getLayoutParams().width = i16;
            ue9Var3.getLayoutParams().height = i16;
            ue9Var3.getLayoutParams().width = i16;
            ue9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) ue9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) ue9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof aba) {
            float f21 = ((aba) view3).I;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = sh4.y(f3, view3.getWidth(), 2.0f, f6);
                f7 -= f3 - view3.getWidth();
            }
        }
        view4 = view;
        f5 = f7;
        f4 = f6;
        if (i2 != 2) {
        }
        float f192 = f3;
        i4 = i3 >> 1;
        int i152 = round >> 1;
        float f202 = f192 / i4;
        this.g = 0.0f;
        this.h = 0.0f;
        frameLayout = new FrameLayout(context2);
        this.e = frameLayout;
        int i162 = i3;
        int i172 = round;
        View view52 = view4;
        dc7 dc7Var32 = dc7Var2;
        te9 te9Var2 = new te9(this, context2, eVar, view52, z, dc7Var32, yv1Var4, i4, i2, z3, f202, f4, f5, af9Var);
        this.i = te9Var2;
        ue9 ue9Var32 = new ue9(this, context2);
        this.b = ue9Var32;
        ue9Var = new ue9(this, context2);
        this.c = ue9Var;
        ue9Var2 = new ue9(this, context2);
        this.d = ue9Var2;
        if (af9Var.f == null) {
        }
        if (lsbVar == null) {
        }
        ue9Var.getImageReceiver().L(r6);
        ue9Var.getImageReceiver().x0 = r6;
        if (ue9Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(ue9Var);
        ue9Var.getLayoutParams().width = i4;
        ue9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) ue9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) ue9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (lsbVar != null) {
            }
            frameLayout.addView(ue9Var2);
            ue9Var2.getLayoutParams().width = i4;
            ue9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) ue9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) ue9Var2.getLayoutParams()).leftMargin = i6;
        }
        te9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        te9Var2.addView(ue9Var32);
        ue9Var32.getLayoutParams().width = i162;
        ue9Var32.getLayoutParams().height = i162;
        ue9Var32.getLayoutParams().width = i162;
        ue9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) ue9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) ue9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            we9 we9Var = i == 0 ? B : C;
            if (we9Var != null) {
                if (z) {
                    we9Var.c();
                } else {
                    we9Var.l = true;
                }
            }
            i++;
        }
        C = null;
        B = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r22 != 2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (r1.isShowing() == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(e eVar, ne9 ne9Var, hh0 hh0Var, View view, float f, float f2, af9 af9Var, int i, int i2) {
        if (hh0Var == null || af9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (mk7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, hh0Var, view, 0.0f, 0.0f, af9Var, i, 1);
            }
            we9 we9Var = new we9(eVar.getParentActivity(), eVar, ne9Var, hh0Var, view, f, f2, af9Var, i, i2, false);
            if (i2 == 1) {
                C = we9Var;
            } else {
                B = we9Var;
            }
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (i2 != 0) {
                }
                m8 m8Var = yv1Var.p9;
                if (m8Var != null) {
                }
            }
            z = false;
            we9Var.w = z;
            te9 te9Var = we9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                we9Var.k = windowManager;
                nm.x3(windowManager, te9Var, layoutParams);
                we9Var.k.addView(te9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(te9Var);
            }
            hh0Var.invalidate();
            if (!(hh0Var instanceof pd2) || ((pd2) hh0Var).getCurrentMessagesGroup() == null || hh0Var.getParent() == null) {
                return;
            }
            ((View) hh0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((nm.M(40.0f) * 2.0f) / nm.p);
    }

    public static void f() {
        we9 we9Var = B;
        if (we9Var != null) {
            we9Var.s = true;
            we9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        we9 we9Var2 = C;
        if (we9Var2 != null) {
            View view = we9Var2.v;
            if (view instanceof pd2) {
                ((pd2) view).R.b(we9Var2.p);
            } else if (view instanceof pm1) {
                ((pm1) view).d0.b(we9Var2.p);
            }
        }
    }

    public static void g() {
        we9 we9Var = C;
        if (we9Var == null || we9Var.s) {
            return;
        }
        we9Var.s = true;
        we9Var.y = System.currentTimeMillis();
        if (C.a != 1 || System.currentTimeMillis() - E <= 200) {
            return;
        }
        E = System.currentTimeMillis();
        View view = C.v;
        if (view != null) {
            view.performHapticFeedback(3);
        }
    }

    public final void c() {
        try {
            boolean z = this.w;
            te9 te9Var = this.i;
            if (z) {
                this.k.removeView(te9Var);
            } else {
                nm.F2(te9Var);
            }
        } catch (Exception unused) {
        }
    }
}
