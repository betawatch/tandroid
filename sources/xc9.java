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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xc9 {
    public static xc9 B;
    public static xc9 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final vc9 b;
    public final vc9 c;
    public final vc9 d;
    public final FrameLayout e;
    public final xc9 f;
    public float g;
    public float h;
    public final uc9 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final bd9 p;
    public float q;
    public float r;
    public boolean s;
    public final lc9 t;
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
    public xc9(Context context, e eVar, nc9 nc9Var, View view, View view2, float f, float f2, bd9 bd9Var, int i, int i2, boolean z) {
        pa7 pa7Var;
        Context context2;
        e eVar2;
        View view3;
        zc9 zc9Var;
        long j;
        pa7 pa7Var2;
        nc9 nc9Var2;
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
        vc9 vc9Var;
        vc9 vc9Var2;
        TLRPC.TL_availableReaction tL_availableReaction;
        ?? r6;
        int i5;
        TLRPC.Document document;
        String m;
        int i6;
        int i7;
        kw1 kw1Var;
        int i8;
        TLRPC.TL_messageReactions tL_messageReactions;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof vd2;
        if (z2) {
            pa7Var = ((vd2) view).getMessageObject();
            this.n = pa7Var.f1();
            this.o = pa7Var.d1();
        } else if (view instanceof pm1) {
            pa7Var = ((pm1) view).getMessageObject();
            this.n = pa7Var.f1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            pa7Var = null;
        }
        this.p = bd9Var;
        this.a = i2;
        this.v = view;
        zc9 k = z2 ? ((vd2) view).N.k(bd9Var) : view instanceof pm1 ? ((pm1) view).E0.k(bd9Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            zc9Var = k;
            j = 0;
            pa7Var2 = pa7Var;
            nc9Var2 = nc9Var;
            eVar2 = eVar;
            xc9 xc9Var = new xc9(context, eVar2, nc9Var2, view, view3, f, f2, bd9Var, i, 1, true);
            context2 = context;
            this.f = xc9Var;
            C = xc9Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            zc9Var = k;
            j = 0;
            pa7Var2 = pa7Var;
            nc9Var2 = nc9Var;
        }
        kw1 kw1Var2 = eVar2 instanceof kw1 ? (kw1) eVar2 : null;
        if (nc9Var2 != null) {
            cv cvVar = nc9Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= cvVar.getChildCount()) {
                    break;
                }
                if ((cvVar.getChildAt(i9) instanceof lc9) && ((lc9) cvVar.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (lc9) cvVar.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<TLRPC.MessagePeerReaction> arrayList = (pa7Var2 == null || (tL_messageReactions = pa7Var2.k.reactions) == null) ? null : tL_messageReactions.recent_reactions;
            if (arrayList != null && kw1Var2 != null && kw1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        zc0 zc0Var = new zc0((iwb) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long C1 = pa7.C1(arrayList.get(i11).peer_id);
                        if (C1 < j) {
                            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-C1));
                            if (M0 != null) {
                                zc0Var.p(M0);
                                imageReceiver.U(M0, zc0Var, null);
                                wc9 wc9Var = new wc9();
                                wc9Var.a = imageReceiver;
                                float f8 = 100.0f;
                                wc9Var.e = k10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                wc9Var.h = k10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                wc9Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                wc9Var.b = (int) k10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        kw1 kw1Var3 = kw1Var2;
                                        float d = j07.d(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float d2 = j07.d(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f14 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f15 = ((wc9) this.x.get(i13)).f - d;
                                            float f16 = ((wc9) this.x.get(i13)).g - d2;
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
                                        kw1Var2 = kw1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    kw1Var = kw1Var2;
                                    wc9Var.f = f11;
                                    wc9Var.g = f12;
                                } else {
                                    wc9Var.f = j07.d(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    wc9Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    kw1Var = kw1Var2;
                                }
                                this.x.add(wc9Var);
                            }
                            kw1Var = kw1Var2;
                        } else {
                            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(C1));
                            if (X1 != null) {
                                zc0Var.q(X1);
                                imageReceiver.U(X1, zc0Var, null);
                                wc9 wc9Var2 = new wc9();
                                wc9Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                wc9Var2.e = k10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                wc9Var2.h = k10.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                wc9Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                wc9Var2.b = (int) k10.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(wc9Var2);
                            }
                            kw1Var = kw1Var2;
                        }
                    } else {
                        kw1Var = kw1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    kw1Var2 = kw1Var;
                }
            }
        }
        kw1 kw1Var4 = kw1Var2;
        int i14 = i10;
        lc9 lc9Var = this.t;
        boolean z3 = (lc9Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (lc9Var != null) {
                lc9Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (zc9Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f18 = this.j[0];
                    ImageReceiver imageReceiver2 = zc9Var.B;
                    f6 = f18 + (imageReceiver2 == null ? 0.0f : imageReceiver2.L0);
                    f7 = r3[i14] + (imageReceiver2 == null ? 0.0f : imageReceiver2.M0);
                    if (imageReceiver2 != null) {
                        f3 = imageReceiver2.O0;
                    }
                } else {
                    view4 = view;
                    if (view4 != null) {
                        ((View) view4.getParent()).getLocationInWindow(this.j);
                        int[] iArr = this.j;
                        f6 = iArr[0] + f;
                        f7 = iArr[i14] + f2 + (view4 instanceof vd2 ? ((vd2) view4).V : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = bm.M((z && bna.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / bm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = bm.M(350.0f);
                Point point = bm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(bm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / bm.p);
                i3 = round2;
            } else if (z) {
                int M3 = bm.M(bna.j() ? 240.0f : 140.0f);
                round = bna.j() ? (int) ((bm.M(80.0f) * 2.0f) / bm.p) : e();
                i3 = M3;
            } else {
                i3 = bm.M(80.0f);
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
            pa7 pa7Var3 = pa7Var2;
            uc9 uc9Var = new uc9(this, context2, eVar, view5, z, pa7Var3, kw1Var4, i4, i2, z3, f20, f4, f5, bd9Var);
            this.i = uc9Var;
            vc9 vc9Var3 = new vc9(this, context2);
            this.b = vc9Var3;
            vc9Var = new vc9(this, context2);
            this.c = vc9Var;
            vc9Var2 = new vc9(this, context2);
            this.d = vc9Var2;
            tL_availableReaction = bd9Var.f == null ? (TLRPC.TL_availableReaction) dy6.d0(i).r.get(this.p.f) : null;
            if (tL_availableReaction == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && be6.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            document = tL_availableReaction.around_animation;
                            m = a();
                        } else {
                            document = tL_availableReaction.effect_animation;
                            m = bh4.m(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = vc9Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.w1 = op9.l(sb, this.n, "_");
                        vc9Var3.j(ws5.b(document), m, null, null, 0, null);
                        vc9Var3.getImageReceiver().M(0);
                        vc9Var3.getImageReceiver().u0 = false;
                    }
                    if (vc9Var3.getImageReceiver().y() != null) {
                        vc9Var3.getImageReceiver().y().J(0, false, false);
                        vc9Var3.getImageReceiver().y().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    TLRPC.Document document2 = z ? tL_availableReaction.select_animation : tL_availableReaction.appear_animation;
                    ImageReceiver imageReceiver4 = vc9Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.w1 = op9.l(sb2, this.n, "_");
                    vc9Var.j(ws5.b(document2), bh4.m(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    TLRPC.Document document3 = tL_availableReaction.activate_animation;
                    ImageReceiver imageReceiver5 = vc9Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.w1 = op9.l(sb3, this.n, "_");
                    vc9Var.j(ws5.b(document3), bh4.m(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (bd9Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    qm qmVar = new qm(1, i, bd9Var.g);
                    qmVar.o(vc9Var);
                    vc9Var.I = qmVar;
                    if (vc9Var.K) {
                        qmVar.b(vc9Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        qm qmVar2 = new qm(2, i, bd9Var.g);
                        qmVar2.o(vc9Var);
                        vc9Var.I = qmVar2;
                        if (vc9Var.K) {
                            qmVar2.b(vc9Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    qm qmVar3 = new qm(2, i, bd9Var.g);
                    qmVar3.setColorFilter(new PorterDuffColorFilter(pa7Var3 != null ? nwb.w0(pa7Var3.Q5() ? pa7Var3.P3() ? nwb.Jc : nwb.rk : pa7Var3.P3() ? nwb.vk : nwb.uk, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    vc9Var3.J = sm.a(qmVar3, z4, !z4);
                    r6 = 0;
                    uc9Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            vc9Var.getImageReceiver().M(r6);
            vc9Var.getImageReceiver().u0 = r6;
            if (vc9Var.getImageReceiver().y() != null) {
                if (i2 == 2) {
                    vc9Var.getImageReceiver().y().J(vc9Var.getImageReceiver().y().e[r6] - i5, r6, r6);
                } else {
                    vc9Var.getImageReceiver().y().J(r6, r6, r6);
                    vc9Var.getImageReceiver().y().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(vc9Var);
            vc9Var.getLayoutParams().width = i4;
            vc9Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) vc9Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) vc9Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tL_availableReaction != null) {
                    vc9Var2.getImageReceiver().d0(ws5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
                }
                frameLayout.addView(vc9Var2);
                vc9Var2.getLayoutParams().width = i4;
                vc9Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) vc9Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) vc9Var2.getLayoutParams()).leftMargin = i6;
            }
            uc9Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            uc9Var.addView(vc9Var3);
            vc9Var3.getLayoutParams().width = i16;
            vc9Var3.getLayoutParams().height = i16;
            vc9Var3.getLayoutParams().width = i16;
            vc9Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) vc9Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) vc9Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof u8a) {
            float f21 = ((u8a) view3).H;
            if (f21 > 0.0f) {
                f3 = view3.getWidth() * ((f21 * 2.0f) + 1.0f);
                f6 = bh4.x(f3, view3.getWidth(), 2.0f, f6);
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
        pa7 pa7Var32 = pa7Var2;
        uc9 uc9Var2 = new uc9(this, context2, eVar, view52, z, pa7Var32, kw1Var4, i4, i2, z3, f202, f4, f5, bd9Var);
        this.i = uc9Var2;
        vc9 vc9Var32 = new vc9(this, context2);
        this.b = vc9Var32;
        vc9Var = new vc9(this, context2);
        this.c = vc9Var;
        vc9Var2 = new vc9(this, context2);
        this.d = vc9Var2;
        if (bd9Var.f == null) {
        }
        if (tL_availableReaction == null) {
        }
        vc9Var.getImageReceiver().M(r6);
        vc9Var.getImageReceiver().u0 = r6;
        if (vc9Var.getImageReceiver().y() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(vc9Var);
        vc9Var.getLayoutParams().width = i4;
        vc9Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) vc9Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) vc9Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tL_availableReaction != null) {
            }
            frameLayout.addView(vc9Var2);
            vc9Var2.getLayoutParams().width = i4;
            vc9Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) vc9Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) vc9Var2.getLayoutParams()).leftMargin = i6;
        }
        uc9Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        uc9Var2.addView(vc9Var32);
        vc9Var32.getLayoutParams().width = i162;
        vc9Var32.getLayoutParams().height = i162;
        vc9Var32.getLayoutParams().width = i162;
        vc9Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) vc9Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) vc9Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            xc9 xc9Var = i == 0 ? B : C;
            if (xc9Var != null) {
                if (z) {
                    xc9Var.c();
                } else {
                    xc9Var.l = true;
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
    public static void d(e eVar, nc9 nc9Var, rg0 rg0Var, View view, float f, float f2, bd9 bd9Var, int i, int i2) {
        if (rg0Var == null || bd9Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (xi7.e1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, rg0Var, view, 0.0f, 0.0f, bd9Var, i, 1);
            }
            xc9 xc9Var = new xc9(eVar.getParentActivity(), eVar, nc9Var, rg0Var, view, f, f2, bd9Var, i, i2, false);
            if (i2 == 1) {
                C = xc9Var;
            } else {
                B = xc9Var;
            }
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = kw1Var.i9;
                if (o8Var != null) {
                }
            }
            z = false;
            xc9Var.w = z;
            uc9 uc9Var = xc9Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                xc9Var.k = windowManager;
                bm.v3(windowManager, uc9Var, layoutParams);
                xc9Var.k.addView(uc9Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(uc9Var);
            }
            rg0Var.invalidate();
            if (!(rg0Var instanceof vd2) || ((vd2) rg0Var).getCurrentMessagesGroup() == null || rg0Var.getParent() == null) {
                return;
            }
            ((View) rg0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((bm.M(40.0f) * 2.0f) / bm.p);
    }

    public static void f() {
        xc9 xc9Var = B;
        if (xc9Var != null) {
            xc9Var.s = true;
            xc9Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        xc9 xc9Var2 = C;
        if (xc9Var2 != null) {
            View view = xc9Var2.v;
            if (view instanceof vd2) {
                ((vd2) view).N.b(xc9Var2.p);
            } else if (view instanceof pm1) {
                ((pm1) view).E0.b(xc9Var2.p);
            }
        }
    }

    public static void g() {
        xc9 xc9Var = C;
        if (xc9Var == null || xc9Var.s) {
            return;
        }
        xc9Var.s = true;
        xc9Var.y = System.currentTimeMillis();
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
            uc9 uc9Var = this.i;
            if (z) {
                this.k.removeView(uc9Var);
            } else {
                bm.E2(uc9Var);
            }
        } catch (Exception unused) {
        }
    }
}
