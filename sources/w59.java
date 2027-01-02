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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w59 {
    public static w59 B;
    public static w59 C;
    public static int D;
    public static long E;
    public boolean A;
    public final int a;
    public final u59 b;
    public final u59 c;
    public final u59 d;
    public final FrameLayout e;
    public final w59 f;
    public float g;
    public float h;
    public final t59 i;
    public WindowManager k;
    public boolean l;
    public float m;
    public final int n;
    public final long o;
    public final a69 p;
    public float q;
    public float r;
    public boolean s;
    public final m59 t;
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
    public w59(Context context, e eVar, o59 o59Var, View view, View view2, float f, float f2, a69 a69Var, int i, int i2, boolean z) {
        n57 n57Var;
        Context context2;
        e eVar2;
        View view3;
        y59 y59Var;
        long j;
        n57 n57Var2;
        o59 o59Var2;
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
        u59 u59Var;
        u59 u59Var2;
        tfb tfbVar;
        ?? r6;
        int i5;
        dsb dsbVar;
        String p;
        int i6;
        int i7;
        ku1 ku1Var;
        int i8;
        sfc sfcVar;
        this.t = null;
        this.z = z;
        boolean z2 = view instanceof nb2;
        if (z2) {
            n57Var = ((nb2) view).getMessageObject();
            this.n = n57Var.j1();
            this.o = n57Var.h1();
        } else if (view instanceof pl1) {
            n57Var = ((pl1) view).getMessageObject();
            this.n = n57Var.j1();
            this.o = 0L;
        } else {
            this.n = 0;
            this.o = 0L;
            n57Var = null;
        }
        this.p = a69Var;
        this.a = i2;
        this.v = view;
        y59 k = z2 ? ((nb2) view).R.k(a69Var) : view instanceof pl1 ? ((pl1) view).d0.k(a69Var) : null;
        if (z && i2 == 2) {
            view3 = view2;
            y59Var = k;
            j = 0;
            n57Var2 = n57Var;
            o59Var2 = o59Var;
            eVar2 = eVar;
            w59 w59Var = new w59(context, eVar2, o59Var2, view, view3, f, f2, a69Var, i, 1, true);
            context2 = context;
            this.f = w59Var;
            C = w59Var;
        } else {
            context2 = context;
            eVar2 = eVar;
            view3 = view2;
            y59Var = k;
            j = 0;
            n57Var2 = n57Var;
            o59Var2 = o59Var;
        }
        ku1 ku1Var2 = eVar2 instanceof ku1 ? (ku1) eVar2 : null;
        if (o59Var2 != null) {
            b78 b78Var = o59Var2.b;
            int i9 = 0;
            while (true) {
                if (i9 >= b78Var.getChildCount()) {
                    break;
                }
                if ((b78Var.getChildAt(i9) instanceof m59) && ((m59) b78Var.getChildAt(i9)).e.equals(this.p)) {
                    this.t = (m59) b78Var.getChildAt(i9);
                    break;
                }
                i9++;
            }
        }
        int i10 = 1;
        if (i2 == 1) {
            Random random = new Random();
            ArrayList<lfc> arrayList = (n57Var2 == null || (sfcVar = n57Var2.k.reactions) == null) ? null : sfcVar.recent_reactions;
            if (arrayList != null && ku1Var2 != null && ku1Var2.a() < j) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    if (this.p.equals(arrayList.get(i11).reaction) && arrayList.get(i11).unread) {
                        md0 md0Var = new md0((ave) null);
                        i8 = i10;
                        ImageReceiver imageReceiver = new ImageReceiver(null);
                        long G1 = n57.G1(arrayList.get(i11).peer_id);
                        if (G1 < j) {
                            jlb O0 = rd7.w1(i).O0(Long.valueOf(-G1));
                            if (O0 != null) {
                                md0Var.o(O0);
                                imageReceiver.S(O0, md0Var, null);
                                v59 v59Var = new v59();
                                v59Var.a = imageReceiver;
                                float f8 = 100.0f;
                                v59Var.e = b50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                v59Var.h = b50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                v59Var.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f9 = 0.4f;
                                v59Var.b = (int) b50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f10 = 0.2f;
                                if (this.x.isEmpty()) {
                                    float f11 = 0.0f;
                                    float f12 = 0.0f;
                                    float f13 = 0.0f;
                                    int i12 = 0;
                                    while (i12 < 10) {
                                        ku1 ku1Var3 = ku1Var2;
                                        float f14 = tm6.f(Math.abs(random.nextInt() % 100), 0.6f, f8, f10);
                                        float f15 = tm6.f(Math.abs(random.nextInt() % 100), f9, f8, f10);
                                        float f16 = 2.1474836E9f;
                                        for (int i13 = 0; i13 < this.x.size(); i13++) {
                                            float f17 = ((v59) this.x.get(i13)).f - f14;
                                            float f18 = ((v59) this.x.get(i13)).g - f15;
                                            float f19 = (f18 * f18) + (f17 * f17);
                                            if (f19 < f16) {
                                                f16 = f19;
                                            }
                                        }
                                        if (f16 > f13) {
                                            f12 = f15;
                                            f11 = f14;
                                            f13 = f16;
                                        }
                                        i12++;
                                        ku1Var2 = ku1Var3;
                                        f8 = 100.0f;
                                        f10 = 0.2f;
                                        f9 = 0.4f;
                                    }
                                    ku1Var = ku1Var2;
                                    v59Var.f = f11;
                                    v59Var.g = f12;
                                } else {
                                    v59Var.f = tm6.f(Math.abs(random.nextInt() % 100), 0.6f, 100.0f, 0.2f);
                                    v59Var.g = (Math.abs(random.nextInt() % 100) * 0.4f) / 100.0f;
                                    ku1Var = ku1Var2;
                                }
                                this.x.add(v59Var);
                            }
                            ku1Var = ku1Var2;
                        } else {
                            w8d b2 = rd7.w1(i).b2(Long.valueOf(G1));
                            if (b2 != null) {
                                md0Var.p(b2);
                                imageReceiver.S(b2, md0Var, null);
                                v59 v59Var2 = new v59();
                                v59Var2.a = imageReceiver;
                                float f82 = 100.0f;
                                v59Var2.e = b50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.1f, 0.3f);
                                v59Var2.h = b50.B(Math.abs(random.nextInt() % 100), 100.0f, 0.4f, 0.8f);
                                v59Var2.i = (Math.abs(random.nextInt() % 100) * 60) / 100.0f;
                                float f92 = 0.4f;
                                v59Var2.b = (int) b50.B(Math.abs(random.nextInt() % 100), 100.0f, 200.0f, 400.0f);
                                float f102 = 0.2f;
                                if (this.x.isEmpty()) {
                                }
                                this.x.add(v59Var2);
                            }
                            ku1Var = ku1Var2;
                        }
                    } else {
                        ku1Var = ku1Var2;
                        i8 = i10;
                    }
                    i11++;
                    i10 = i8;
                    ku1Var2 = ku1Var;
                }
            }
        }
        ku1 ku1Var4 = ku1Var2;
        int i14 = i10;
        m59 m59Var = this.t;
        boolean z3 = (m59Var == null && (f == 0.0f || f2 == 0.0f)) ? 0 : i14;
        if (view3 == null) {
            if (m59Var != null) {
                m59Var.getLocationOnScreen(this.j);
                float x = this.j[0] + this.t.b.getX();
                float y = this.j[i14] + this.t.b.getY();
                f3 = this.t.getScaleX() * this.t.b.getWidth();
                view4 = view;
                f4 = x;
                f5 = y;
            } else {
                if (y59Var != null) {
                    view4 = view;
                    view4.getLocationInWindow(this.j);
                    float f20 = this.j[0];
                    ImageReceiver imageReceiver2 = y59Var.B;
                    f6 = f20 + (imageReceiver2 == null ? 0.0f : imageReceiver2.O0);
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
                        f7 = iArr[i14] + f2 + (view4 instanceof nb2 ? ((nb2) view4).c0 : 0);
                    } else {
                        f3 = 0.0f;
                        f4 = f;
                        f5 = f2;
                    }
                }
                f3 = 0.0f;
            }
            if (i2 != 2) {
                int M = pm.M((z && yda.j()) ? 60.0f : 34.0f);
                round = (int) ((M * 2.0f) / pm.p);
                i3 = M;
            } else if (i2 != i14) {
                int M2 = pm.M(350.0f);
                Point point = pm.q;
                int round2 = Math.round(Math.min(M2, Math.min(point.x, point.y)) * 0.8f);
                round = (int) (Math.round(Math.min(pm.M(350.0f), Math.min(point.x, point.y)) * 0.7f) / pm.p);
                i3 = round2;
            } else if (z) {
                int M3 = pm.M(yda.j() ? 240.0f : 140.0f);
                round = yda.j() ? (int) ((pm.M(80.0f) * 2.0f) / pm.p) : e();
                i3 = M3;
            } else {
                i3 = pm.M(80.0f);
                round = e();
            }
            float f21 = f3;
            i4 = i3 >> 1;
            int i15 = round >> 1;
            float f22 = f21 / i4;
            this.g = 0.0f;
            this.h = 0.0f;
            frameLayout = new FrameLayout(context2);
            this.e = frameLayout;
            int i16 = i3;
            int i17 = round;
            View view5 = view4;
            n57 n57Var3 = n57Var2;
            t59 t59Var = new t59(this, context2, eVar, view5, z, n57Var3, ku1Var4, i4, i2, z3, f22, f4, f5, a69Var);
            this.i = t59Var;
            u59 u59Var3 = new u59(this, context2);
            this.b = u59Var3;
            u59Var = new u59(this, context2);
            this.c = u59Var;
            u59Var2 = new u59(this, context2);
            this.d = u59Var2;
            tfbVar = a69Var.f == null ? (tfb) ut6.e0(i).r.get(this.p.f) : null;
            if (tfbVar == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                i5 = 1;
                int i18 = 2;
                if (i2 != 2) {
                    if ((i2 == 1 && a3i.e(4112)) || i2 == 0) {
                        if (i2 == 1) {
                            dsbVar = tfbVar.around_animation;
                            p = a();
                        } else {
                            dsbVar = tfbVar.effect_animation;
                            p = vd4.p(i17, i17, "_");
                        }
                        ImageReceiver imageReceiver3 = u59Var3.getImageReceiver();
                        StringBuilder sb = new StringBuilder();
                        int i19 = D;
                        D = i19 + 1;
                        sb.append(i19);
                        sb.append("_");
                        imageReceiver3.y1 = dja.k(sb, this.n, "_");
                        u59Var3.j(vo5.b(dsbVar), p, null, null, 0, null);
                        u59Var3.getImageReceiver().L(0);
                        u59Var3.getImageReceiver().x0 = false;
                    }
                    if (u59Var3.getImageReceiver().x() != null) {
                        u59Var3.getImageReceiver().x().J(0, false, false);
                        u59Var3.getImageReceiver().x().start();
                    }
                    i18 = 2;
                }
                if (i2 == i18) {
                    dsb dsbVar2 = z ? tfbVar.select_animation : tfbVar.appear_animation;
                    ImageReceiver imageReceiver4 = u59Var.getImageReceiver();
                    StringBuilder sb2 = new StringBuilder();
                    int i20 = D;
                    D = i20 + 1;
                    sb2.append(i20);
                    sb2.append("_");
                    imageReceiver4.y1 = dja.k(sb2, this.n, "_");
                    u59Var.j(vo5.b(dsbVar2), vd4.p(i15, i15, "_"), null, null, 0, null);
                } else if (i2 == 0) {
                    dsb dsbVar3 = tfbVar.activate_animation;
                    ImageReceiver imageReceiver5 = u59Var.getImageReceiver();
                    StringBuilder sb3 = new StringBuilder();
                    int i21 = D;
                    D = i21 + 1;
                    sb3.append(i21);
                    sb3.append("_");
                    imageReceiver5.y1 = dja.k(sb3, this.n, "_");
                    u59Var.j(vo5.b(dsbVar3), vd4.p(i15, i15, "_"), null, null, 0, null);
                }
            } else {
                if (a69Var.g == j) {
                    this.l = true;
                    return;
                }
                if (i2 == 0) {
                    i5 = 1;
                    en enVar = new en(1, i, a69Var.g);
                    enVar.o(u59Var);
                    u59Var.L = enVar;
                    if (u59Var.N) {
                        enVar.b(u59Var);
                    }
                } else {
                    i5 = 1;
                    if (i2 == 2) {
                        en enVar2 = new en(2, i, a69Var.g);
                        enVar2.o(u59Var);
                        u59Var.L = enVar2;
                        if (u59Var.N) {
                            enVar2.b(u59Var);
                        }
                    }
                }
                if (i2 == 0 || i2 == i5) {
                    en enVar3 = new en(2, i, a69Var.g);
                    enVar3.setColorFilter(new PorterDuffColorFilter(n57Var3 != null ? eve.u0(n57Var3.f6() ? n57Var3.c4() ? eve.Dc : eve.lk : n57Var3.c4() ? eve.pk : eve.ok, eVar != null ? eVar.getResourceProvider() : null) : -1, PorterDuff.Mode.SRC_IN));
                    boolean z4 = i2 == 0 ? i5 : 0;
                    u59Var3.M = gn.a(enVar3, z4, !z4);
                    r6 = 0;
                    t59Var.setClipChildren(false);
                } else {
                    r6 = 0;
                }
            }
            u59Var.getImageReceiver().L(r6);
            u59Var.getImageReceiver().x0 = r6;
            if (u59Var.getImageReceiver().x() != null) {
                if (i2 == 2) {
                    u59Var.getImageReceiver().x().J(u59Var.getImageReceiver().x().e[r6] - i5, r6, r6);
                } else {
                    u59Var.getImageReceiver().x().J(r6, r6, r6);
                    u59Var.getImageReceiver().x().start();
                }
            }
            i6 = i16 - i4;
            i7 = i6 >> 1;
            i6 = i2 == i5 ? i7 : i6;
            frameLayout.addView(u59Var);
            u59Var.getLayoutParams().width = i4;
            u59Var.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) u59Var.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) u59Var.getLayoutParams()).leftMargin = i6;
            if (i2 != i5 && !z) {
                if (tfbVar != null) {
                    u59Var2.getImageReceiver().b0(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", null, "webp", tfbVar, 1);
                }
                frameLayout.addView(u59Var2);
                u59Var2.getLayoutParams().width = i4;
                u59Var2.getLayoutParams().height = i4;
                ((FrameLayout.LayoutParams) u59Var2.getLayoutParams()).topMargin = i7;
                ((FrameLayout.LayoutParams) u59Var2.getLayoutParams()).leftMargin = i6;
            }
            t59Var.addView(frameLayout);
            frameLayout.getLayoutParams().width = i16;
            frameLayout.getLayoutParams().height = i16;
            int i22 = -i7;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i22;
            int i23 = -i6;
            ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i23;
            t59Var.addView(u59Var3);
            u59Var3.getLayoutParams().width = i16;
            u59Var3.getLayoutParams().height = i16;
            u59Var3.getLayoutParams().width = i16;
            u59Var3.getLayoutParams().height = i16;
            ((FrameLayout.LayoutParams) u59Var3.getLayoutParams()).topMargin = i22;
            ((FrameLayout.LayoutParams) u59Var3.getLayoutParams()).leftMargin = i23;
            frameLayout.setPivotX(i6);
            frameLayout.setPivotY(i7);
        }
        view3.getLocationOnScreen(this.j);
        int[] iArr2 = this.j;
        f6 = iArr2[0];
        f7 = iArr2[i14];
        f3 = view3.getScaleX() * view3.getWidth();
        if (view3 instanceof n0a) {
            float f23 = ((n0a) view3).I;
            if (f23 > 0.0f) {
                f3 = view3.getWidth() * ((f23 * 2.0f) + 1.0f);
                f6 = vd4.z(f3, view3.getWidth(), 2.0f, f6);
                f7 -= f3 - view3.getWidth();
            }
        }
        view4 = view;
        f5 = f7;
        f4 = f6;
        if (i2 != 2) {
        }
        float f212 = f3;
        i4 = i3 >> 1;
        int i152 = round >> 1;
        float f222 = f212 / i4;
        this.g = 0.0f;
        this.h = 0.0f;
        frameLayout = new FrameLayout(context2);
        this.e = frameLayout;
        int i162 = i3;
        int i172 = round;
        View view52 = view4;
        n57 n57Var32 = n57Var2;
        t59 t59Var2 = new t59(this, context2, eVar, view52, z, n57Var32, ku1Var4, i4, i2, z3, f222, f4, f5, a69Var);
        this.i = t59Var2;
        u59 u59Var32 = new u59(this, context2);
        this.b = u59Var32;
        u59Var = new u59(this, context2);
        this.c = u59Var;
        u59Var2 = new u59(this, context2);
        this.d = u59Var2;
        if (a69Var.f == null) {
        }
        if (tfbVar == null) {
        }
        u59Var.getImageReceiver().L(r6);
        u59Var.getImageReceiver().x0 = r6;
        if (u59Var.getImageReceiver().x() != null) {
        }
        i6 = i162 - i4;
        i7 = i6 >> 1;
        if (i2 == i5) {
        }
        frameLayout.addView(u59Var);
        u59Var.getLayoutParams().width = i4;
        u59Var.getLayoutParams().height = i4;
        ((FrameLayout.LayoutParams) u59Var.getLayoutParams()).topMargin = i7;
        ((FrameLayout.LayoutParams) u59Var.getLayoutParams()).leftMargin = i6;
        if (i2 != i5) {
            if (tfbVar != null) {
            }
            frameLayout.addView(u59Var2);
            u59Var2.getLayoutParams().width = i4;
            u59Var2.getLayoutParams().height = i4;
            ((FrameLayout.LayoutParams) u59Var2.getLayoutParams()).topMargin = i7;
            ((FrameLayout.LayoutParams) u59Var2.getLayoutParams()).leftMargin = i6;
        }
        t59Var2.addView(frameLayout);
        frameLayout.getLayoutParams().width = i162;
        frameLayout.getLayoutParams().height = i162;
        int i222 = -i7;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = i222;
        int i232 = -i6;
        ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).leftMargin = i232;
        t59Var2.addView(u59Var32);
        u59Var32.getLayoutParams().width = i162;
        u59Var32.getLayoutParams().height = i162;
        u59Var32.getLayoutParams().width = i162;
        u59Var32.getLayoutParams().height = i162;
        ((FrameLayout.LayoutParams) u59Var32.getLayoutParams()).topMargin = i222;
        ((FrameLayout.LayoutParams) u59Var32.getLayoutParams()).leftMargin = i232;
        frameLayout.setPivotX(i6);
        frameLayout.setPivotY(i7);
    }

    public static String a() {
        return e() + "_" + e() + "_nolimit_pcache";
    }

    public static void b(boolean z) {
        int i = 0;
        while (i < 2) {
            w59 w59Var = i == 0 ? B : C;
            if (w59Var != null) {
                if (z) {
                    w59Var.c();
                } else {
                    w59Var.l = true;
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
    public static void d(e eVar, o59 o59Var, ah0 ah0Var, View view, float f, float f2, a69 a69Var, int i, int i2) {
        if (ah0Var == null || a69Var == null || eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        boolean z = true;
        if (rd7.g1().getBoolean("view_animations", true)) {
            if (i2 == 2 || i2 == 0) {
                d(eVar, null, ah0Var, view, 0.0f, 0.0f, a69Var, i, 1);
            }
            w59 w59Var = new w59(eVar.getParentActivity(), eVar, o59Var, ah0Var, view, f, f2, a69Var, i, i2, false);
            if (i2 == 1) {
                C = w59Var;
            } else {
                B = w59Var;
            }
            if (eVar instanceof ku1) {
                ku1 ku1Var = (ku1) eVar;
                if (i2 != 0) {
                }
                o8 o8Var = ku1Var.p9;
                if (o8Var != null) {
                }
            }
            z = false;
            w59Var.w = z;
            t59 t59Var = w59Var.i;
            if (z) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.type = 1000;
                layoutParams.flags = 65816;
                layoutParams.format = -3;
                WindowManager windowManager = eVar.getParentActivity().getWindowManager();
                w59Var.k = windowManager;
                pm.x3(windowManager, t59Var, layoutParams);
                w59Var.k.addView(t59Var, layoutParams);
            } else {
                ((FrameLayout) eVar.getParentActivity().getWindow().getDecorView()).addView(t59Var);
            }
            ah0Var.invalidate();
            if (!(ah0Var instanceof nb2) || ((nb2) ah0Var).getCurrentMessagesGroup() == null || ah0Var.getParent() == null) {
                return;
            }
            ((View) ah0Var.getParent()).invalidate();
        }
    }

    public static int e() {
        return (int) ((pm.M(40.0f) * 2.0f) / pm.p);
    }

    public static void f() {
        w59 w59Var = B;
        if (w59Var != null) {
            w59Var.s = true;
            w59Var.y = System.currentTimeMillis();
            if (B.a != 0 || System.currentTimeMillis() - E <= 200) {
                return;
            }
            E = System.currentTimeMillis();
            B.v.performHapticFeedback(3);
            return;
        }
        g();
        w59 w59Var2 = C;
        if (w59Var2 != null) {
            View view = w59Var2.v;
            if (view instanceof nb2) {
                ((nb2) view).R.b(w59Var2.p);
            } else if (view instanceof pl1) {
                ((pl1) view).d0.b(w59Var2.p);
            }
        }
    }

    public static void g() {
        w59 w59Var = C;
        if (w59Var == null || w59Var.s) {
            return;
        }
        w59Var.s = true;
        w59Var.y = System.currentTimeMillis();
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
            t59 t59Var = this.i;
            if (z) {
                this.k.removeView(t59Var);
            } else {
                pm.F2(t59Var);
            }
        } catch (Exception unused) {
        }
    }
}
