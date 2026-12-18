// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z30 extends jz0 implements r18, zv3 {
    public static z30 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final p30 A1;
    public float A2;
    public final q30 B1;
    public int B2;
    public final e30 C1;
    public long C2;
    public final f30 D1;
    public long D2;
    public final q30 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final rk2 G1;
    public final o1 G2;
    public c8 H1;
    public k30 H2;
    public final g30 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final kg6 K1;
    public final m30 K2;
    public final r30 L1;
    public ValueAnimator L2;
    public final t3b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final n6b O1;
    public int O2;
    public final x7 P1;
    public int P2;
    public boolean Q1;
    public int Q2;
    public final c8[] R1;
    public final TextView S1;
    public final t7 T1;
    public final c8 U1;
    public final c8 V1;
    public final c8 W1;
    public final c8 X1;
    public final ImageView Y1;
    public final zu8 Z1;
    public final c30 a2;
    public final xf0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final j7b g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final o30 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public zo7 o2;
    public boolean p1;
    public ArrayList p2;
    public final h30 q1;
    public ug7 q2;
    public final ug6 r1;
    public boolean r2;
    public final y30 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final c30 w1;
    public int w2;
    public final f71 x1;
    public final int x2;
    public final f71 y1;
    public final LaunchActivity y2;
    public final e66 z1;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z30(Activity activity, final f6c f6cVar) {
        super(1, f6cVar, (Context) activity, true);
        int i;
        s6 s6Var;
        TLRPC.User X1;
        byte b = 1;
        c8[] c8VarArr = new c8[6];
        this.R1 = c8VarArr;
        View[] viewArr = new View[5];
        this.f2 = viewArr;
        this.j2 = true;
        this.k2 = -1;
        this.s2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.A2 = -1.0f;
        this.F2 = -1.0f;
        this.G2 = new o1(this, (byte) 5);
        this.K2 = new m30(this);
        this.n = true;
        D();
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            i = ug7Var.K1;
            this.a = i;
        } else {
            i = ztc.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = bw3.q(i).k();
        v18.f(this.a).b(this, v18.h2);
        v18.f(this.a).b(this, v18.i2);
        v18.f(this.a).b(this, v18.j2);
        v18.f(this.a).b(this, v18.g2);
        v18.f(this.a).b(this, v18.a2);
        v18.f(this.a).b(this, v18.Z1);
        v18.f(this.a).b(this, v18.M0);
        v18.f(this.a).b(this, v18.N0);
        v18.f(this.a).b(this, v18.Y3);
        v18.e().b(this, v18.O4);
        n30 n30Var = new n30(this, activity);
        this.b = n30Var;
        final byte b2 = 0;
        n30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        o30 o30Var = new o30(this, activity, f6cVar, b2);
        this.l1 = o30Var;
        o30Var.setBackgroundColor(0);
        o30Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = j6c.xj;
        m7c.l(o30Var, 1, i3, f6cVar);
        m7c.l(o30Var, 3, j6c.wj, f6cVar);
        m7c.l(o30Var, 5, i3, f6cVar);
        m7c.l(o30Var, 6, j6c.yj, f6cVar);
        o30Var.setOccupyStatusBar(true);
        s6 w = o30Var.w();
        w.setLayoutParams(zdf.e(-1, -1, v18.D1));
        View view = new View(activity);
        this.k1 = view;
        m7c.h(j6c.b5, f6cVar, view);
        o30Var.addView(view, 0, zdf.e(-1, -1, v18.D1));
        view.setAlpha(0.0f);
        o30Var.setAlpha(0.0f);
        o30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.n1 = view3;
        m7c.h(j6c.P5, f6cVar, view3);
        c30 c30Var = new c30(this, activity, (byte) 2);
        this.w1 = c30Var;
        p30 p30Var = new p30(this, activity);
        this.A1 = p30Var;
        c30Var.addView(p30Var, zdf.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        q30 q30Var = new q30(this, activity, activity, b2);
        this.B1 = q30Var;
        c30Var.addView(q30Var, zdf.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        q30 q30Var2 = new q30(this, activity, activity, b);
        this.E1 = q30Var2;
        c30Var.addView(q30Var2, zdf.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        r30 r30Var = new r30(this, activity, f6cVar);
        this.L1 = r30Var;
        r30Var.setLineWidth(4);
        r30Var.setDelegate(new y2a((Object) this, (byte) 7));
        r30Var.setReportChanges(true);
        c30Var.addView(r30Var, zdf.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        j7b j7bVar = new j7b(new ns4(0.0f));
        k7b k7bVar = new k7b();
        k7bVar.b(750.0f);
        k7bVar.a(1.0f);
        j7bVar.m = k7bVar;
        j7bVar.b(new z20(this, b2));
        this.g2 = j7bVar;
        kg6 kg6Var = new kg6(activity);
        this.K1 = kg6Var;
        kg6Var.setVisibility(4);
        m7c.h(j6c.Cj, f6cVar, kg6Var);
        kg6Var.setProgressColor(j6c.u0(j6c.Ej, this.K0));
        c30Var.addView(kg6Var, zdf.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        this.M1 = t3bVar;
        t3bVar.setTextSize(12);
        t3bVar.l("0:00", false);
        int i4 = j6c.Bj;
        m7c.W(t3bVar, i4, f6cVar);
        t3bVar.setImportantForAccessibility(2);
        c30Var.addView(t3bVar, zdf.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        m7c.X(textView, i4, f6cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        c30Var.addView(textView, zdf.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, j6c.u0(i4, this.K0), false, f6cVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-cm.M(224.0f));
        t7Var.setContentDescription(on6.M0(2131754800, null));
        t7Var.setDelegate(new m20(this, b2));
        n6b n6bVar = new n6b();
        this.O1 = n6bVar;
        t7Var.setIcon(n6bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), f6cVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new n20(this, b2));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, on6.M0(2131744790, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, on6.M0(2131744791, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, on6.M0(2131744792, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, on6.M0(2131744794, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, on6.M0(2131744788, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, on6.M0(2131744789, null));
        if (cm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(cm.M(8.0f));
        t7Var.setAdditionalYOffset(-cm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        c30Var.addView(t7Var, zdf.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, f6cVar, b));
        Q0(false);
        c30 c30Var2 = new c30(this, activity, b2);
        c30Var.addView(c30Var2, zdf.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, f6cVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-cm.M(166.0f));
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i5, this.K0), 1, cm.M(18.0f));
        i7c M = m7c.M(i5);
        t7Var2.setBackground(c0);
        m7c.j(t7Var2, c0, null, M, f6cVar);
        c30Var2.addView(t7Var2, zdf.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: o20
            public final /* synthetic */ z30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                z30 z30Var = this.b;
                switch (b3) {
                    case 0:
                        z30Var.T0();
                        z30Var.T1.U(null, null);
                        break;
                    default:
                        g30 g30Var = z30Var.I1;
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null) {
                            char c = 1;
                            y56 J = y56.J(z30Var.c, z30Var.K0, view4, true);
                            y56 x0 = z30Var.x0(J, ug7Var2);
                            byte b4 = 0;
                            if (!z30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, on6.M0(2131753902, null), new t20(J, x0, b4), !z30Var.r2);
                                if (!z30Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, on6.M0(2131750541, null), new u20(z30Var, J, b4), !z30Var.r2);
                            J.l(R.drawable.msg_shareout, on6.M0(2131745057, null), new u20(z30Var, J, c == true ? 1 : 0), !z30Var.r2);
                            J.l(R.drawable.msg_message, on6.M0(2131744940, null), new u20(z30Var, J, (byte) 2), ug7Var2.f1() > 0);
                            if (z30Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                z30Var.H1 = c8Var;
                                c8Var.k(on6.M0(2131743111, null), R.drawable.menu_video_chromecast, null);
                                z30Var.H1.setOnClickListener(new s(z30Var, J, (byte) 20));
                                cm.E2(g30Var);
                                z30Var.H1.addView(g30Var, 0, zdf.c(-1.0f, -1));
                                z30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new u20(z30Var, J, (byte) 3), on6.M0(2131746251, null), z30Var.D0(), true);
                            J.a0(cm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.U1 = t7Var2.e(3, R.drawable.player_new_repeatone, on6.M0(2131745877, null));
        this.V1 = t7Var2.e(4, R.drawable.player_new_repeatall, on6.M0(2131745880, null));
        t7Var2.a(-1).getLayoutParams().height = cm.M(4.0f);
        this.W1 = t7Var2.e(2, R.drawable.player_new_shuffle, on6.M0(2131744920, null));
        t7Var2.a(-1).getLayoutParams().height = cm.M(4.0f);
        this.X1 = t7Var2.e(1, R.drawable.player_new_order, on6.M0(2131745630, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new m20(this, b));
        int i6 = j6c.Fj;
        int u0 = j6c.u0(i6, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        e30 e30Var = new e30(this, activity, scaledTouchSlop);
        this.C1 = e30Var;
        viewArr[1] = e30Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        e30Var.setScaleType(scaleType);
        e30Var.f(R.raw.player_prev, 20, 20, null);
        e30Var.h(u0, "Triangle 3");
        e30Var.h(u0, "Triangle 4");
        e30Var.h(u0, "Rectangle 4");
        w2a c02 = j6c.c0(j6c.u0(i5, this.K0), 1, cm.M(22.0f));
        i7c M2 = m7c.M(i5);
        e30Var.setBackground(c02);
        m7c.j(e30Var, c02, null, M2, f6cVar);
        c30Var2.addView(e30Var, zdf.e(48, 48, 51));
        e30Var.setContentDescription(on6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        zu8 zu8Var = new zu8(28);
        this.Z1 = zu8Var;
        imageView.setImageDrawable(zu8Var);
        zu8Var.a(!MediaController.x().G(), false);
        m7c.s(imageView, i6, f6cVar, PorterDuff.Mode.MULTIPLY);
        w2a c03 = j6c.c0(j6c.u0(i5, this.K0), 1, cm.M(24.0f));
        i7c M3 = m7c.M(i5);
        imageView.setBackground(c03);
        m7c.j(imageView, c03, null, M3, f6cVar);
        c30Var2.addView(imageView, zdf.e(48, 48, 51));
        imageView.setOnClickListener(new p20((byte) 0));
        f30 f30Var = new f30(this, activity, scaledTouchSlop);
        this.D1 = f30Var;
        viewArr[3] = f30Var;
        f30Var.setScaleType(scaleType);
        f30Var.f(R.raw.player_prev, 20, 20, null);
        f30Var.h(u0, "Triangle 3");
        f30Var.h(u0, "Triangle 4");
        f30Var.h(u0, "Rectangle 4");
        f30Var.setRotation(180.0f);
        w2a c04 = j6c.c0(j6c.u0(i5, this.K0), 1, cm.M(22.0f));
        i7c M4 = m7c.M(i5);
        f30Var.setBackground(c04);
        m7c.j(f30Var, c04, null, M4, f6cVar);
        c30Var2.addView(f30Var, zdf.e(48, 48, 51));
        f30Var.setContentDescription(on6.M0(2131747860, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, f6cVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        rk2 rk2Var = new rk2(activity, R.drawable.ic_ab_other, f6cVar);
        this.G1 = rk2Var;
        t7Var3.setIcon(rk2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-cm.M(197.0f));
        final byte b3 = 1;
        w2a c05 = j6c.c0(j6c.u0(i5, this.K0), 1, cm.M(18.0f));
        i7c M5 = m7c.M(i5);
        t7Var3.setBackground(c05);
        m7c.j(t7Var3, c05, null, M5, f6cVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: o20
            public final /* synthetic */ z30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                z30 z30Var = this.b;
                switch (b32) {
                    case 0:
                        z30Var.T0();
                        z30Var.T1.U(null, null);
                        break;
                    default:
                        g30 g30Var = z30Var.I1;
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null) {
                            char c = 1;
                            y56 J = y56.J(z30Var.c, z30Var.K0, view4, true);
                            y56 x0 = z30Var.x0(J, ug7Var2);
                            byte b4 = 0;
                            if (!z30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, on6.M0(2131753902, null), new t20(J, x0, b4), !z30Var.r2);
                                if (!z30Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, on6.M0(2131750541, null), new u20(z30Var, J, b4), !z30Var.r2);
                            J.l(R.drawable.msg_shareout, on6.M0(2131745057, null), new u20(z30Var, J, c == true ? 1 : 0), !z30Var.r2);
                            J.l(R.drawable.msg_message, on6.M0(2131744940, null), new u20(z30Var, J, (byte) 2), ug7Var2.f1() > 0);
                            if (z30Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                z30Var.H1 = c8Var;
                                c8Var.k(on6.M0(2131743111, null), R.drawable.menu_video_chromecast, null);
                                z30Var.H1.setOnClickListener(new s(z30Var, J, (byte) 20));
                                cm.E2(g30Var);
                                z30Var.H1.addView(g30Var, 0, zdf.c(-1.0f, -1));
                                z30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new u20(z30Var, J, (byte) 3), on6.M0(2131746251, null), z30Var.D0(), true);
                            J.a0(cm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        c30Var2.addView(t7Var3, zdf.e(48, 48, 51));
        g30 g30Var = new g30(this, activity, (byte) 0);
        this.I1 = g30Var;
        this.J1 = true;
        try {
            g30Var.setRouteSelector(nf1.c(activity).a());
        } catch (Exception e) {
            pj4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        rk2 rk2Var2 = this.G1;
        if (rk2Var2 != null) {
            rk2Var2.a(hp.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new m20(this, (byte) 2));
        this.F1.setContentDescription(on6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, zdf.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        m7c.s(imageView2, j6c.Q5, f6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, zdf.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i8 = j6c.R5;
        m7c.X(textView2, i8, f6cVar);
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131747853, null));
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
        linearLayout.addView(textView2, zdf.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        m7c.X(textView3, i8, f6cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
        linearLayout.addView(textView3, zdf.t(-2, -2, 17, 0, 6, 0, 0));
        h30 h30Var = new h30(this, activity);
        this.q1 = h30Var;
        h30Var.setClipToPadding(false);
        getContext();
        ug6 ug6Var = new ug6(1, false);
        this.r1 = ug6Var;
        h30Var.setLayoutManager(ug6Var);
        h30Var.setHorizontalScrollBarEnabled(false);
        h30Var.setVerticalScrollBarEnabled(false);
        this.b.addView(h30Var, zdf.e(-1, -1, 51));
        y30 y30Var = new y30(this, activity);
        this.s1 = y30Var;
        h30Var.setAdapter(y30Var);
        m7c.l(h30Var, 21, j6c.u5, f6cVar);
        h30Var.setOnItemClickListener(new m5((byte) 1));
        h30Var.setOnItemLongClickListener(new m20(this, (byte) 3));
        h30Var.setOnScrollListener(new x(this, (byte) 5));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        this.x1 = f71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new mq2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131753910, null));
        f71Var.setText(spannableStringBuilder);
        f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: b30
            public final /* synthetic */ z30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                f6c f6cVar2 = f6cVar;
                z30 z30Var = this.b;
                switch (b5) {
                    case 0:
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var2, true, new vc((byte) 10), false);
                            z30Var.J0(true);
                            xv2.v(null, 2131753898, new d51((FrameLayout) z30Var.b, f6cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        ug7 ug7Var3 = MediaController.x().y0;
                        if (ug7Var3 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var3, false, new vc((byte) 10), false);
                            z30Var.J0(false);
                            xv2.v(null, 2131753897, new d51((FrameLayout) z30Var.b, f6cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(f71Var, zdf.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        f71 f71Var2 = new f71(f6cVar, activity, true);
        f71Var2.setRoundRadius(24);
        f71Var2.e();
        this.y1 = f71Var2;
        f71Var2.setText(on6.M0(2131753903, null));
        f71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: b30
            public final /* synthetic */ z30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                f6c f6cVar2 = f6cVar;
                z30 z30Var = this.b;
                switch (b52) {
                    case 0:
                        ug7 ug7Var2 = MediaController.x().y0;
                        if (ug7Var2 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var2, true, new vc((byte) 10), false);
                            z30Var.J0(true);
                            xv2.v(null, 2131753898, new d51((FrameLayout) z30Var.b, f6cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        ug7 ug7Var3 = MediaController.x().y0;
                        if (ug7Var3 != null && z30Var.y2 != null) {
                            z30Var.G0(ug7Var3, false, new vc((byte) 10), false);
                            z30Var.J0(false);
                            xv2.v(null, 2131753897, new d51((FrameLayout) z30Var.b, f6cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(f71Var2, zdf.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        zo7 zo7Var = MediaController.x().U0;
        this.o2 = zo7Var;
        boolean z = zo7Var != null;
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = D0();
        this.p2 = MediaController.x().V0;
        if (D0()) {
            s6Var = w;
            this.c2 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = w;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new i30(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(on6.M0(2131745440, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(on6.M0(2131745440, null));
        int i9 = j6c.xj;
        m7c.X(searchField, i9, f6cVar);
        m7c.D(searchField, j6c.Bj, f6cVar);
        m7c.l(searchField, 30, i9, f6cVar);
        if (z) {
            h30Var.y1();
            n0(j6c.u0(j6c.U6, f6cVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            m30 m30Var = this.K2;
            o30 o30Var2 = this.l1;
            m30Var.getClass();
            m30Var.b(o30Var2, 0.0f);
        }
        boolean z2 = this.p2.size() > 1;
        y30Var.h = z2;
        if (z2) {
            h30Var.setVisibility(0);
            h30Var.setTranslationY(0.0f);
        } else {
            h30Var.setVisibility(8);
            h30Var.setTranslationY(cm.q.y);
        }
        y30Var.f();
        this.l1.setTitle(on6.M0(2131753937, null));
        zo7 zo7Var2 = this.o2;
        if (zo7Var2 != null) {
            long j = zo7Var2.b;
            long e2 = ztc.h(this.a).e();
            o30 o30Var3 = this.l1;
            if (j == e2) {
                o30Var3.setTitle(on6.M0(2131746249, null));
            } else {
                o30Var3.setTitle(on6.a0(null, null, 2131746250, gl3.s(this.o2.b)));
            }
        } else if (ug7Var != null && MediaController.x().G0 == null) {
            long B0 = ug7.B0(ug7Var.k);
            boolean B = gl3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ep7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ep7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.l1.setTitle(gz2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == ztc.h(i10).e()) {
                long S1 = ug7Var.S1();
                o30 o30Var4 = this.l1;
                if (S1 == 2666000) {
                    o30Var4.setTitle(on6.M0(2131754237, null));
                } else {
                    o30Var4.setTitle(on6.M0(2131745505, null));
                }
            } else {
                boolean D = gl3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = ep7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.l1.setTitle(gz2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ep7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.l1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            f71Var.setVisibility(8);
            f71Var2.setVisibility(8);
            e66 e66Var = new e66(new j30(this, (byte) 0));
            this.z1 = e66Var;
            e66Var.h(h30Var);
        }
        this.b.addView(this.w1, zdf.e(-1, ((D0() || this.r2) ? 0 : 52) + v18.I2, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, cm.h1(), 83));
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).height = cm.M(((D0() || this.r2) ? 0 : 52) + v18.I2);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = cm.M(v18.I2 + ((D0() || this.r2) ? 0 : 52));
        this.b.addView(this.m1, zdf.c(3.0f, -1));
        this.b.addView(this.l1);
        c30 c30Var3 = new c30(this, activity, (byte) 1);
        this.a2 = c30Var3;
        c30Var3.setAlpha(0.0f);
        c30Var3.setVisibility(4);
        this.c.addView(c30Var3);
        xf0 xf0Var = new xf0(activity);
        this.b2 = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setRoundRadius(cm.M(8.0f));
        xf0Var.setScaleX(0.9f);
        xf0Var.setScaleY(0.9f);
        c30Var3.addView(xf0Var, zdf.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.p1 && y30Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        O0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static qy5 C0(ug7 ug7Var) {
        TLRPC.Document F0 = ug7Var.F0();
        TLRPC.PhotoSize x = F0 != null ? kj4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return qy5.c(x, F0);
        }
        String u0 = ug7Var.u0(true);
        if (u0 != null) {
            return qy5.g(u0);
        }
        return null;
    }

    public final void B0(ug7 ug7Var) {
        ArrayList r;
        TLRPC.TL_document tL_document;
        int i = ztc.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        bp3 bp3Var = new bp3(k);
        if (ug7Var.f1() >= 0) {
            r = ny6.r(ug7Var);
            tL_document = null;
        } else {
            if (!(ug7Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) ug7Var.F0();
            r = null;
        }
        bp3Var.H2 = new ou((Object) this, (Object) r, (Object) tL_document, (Object) ug7Var, (byte) 1);
        launchActivity.t0(bp3Var);
        dismiss();
    }

    public final boolean D0() {
        zo7 zo7Var = this.o2;
        return zo7Var != null && zo7Var.b == ztc.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null || (launchActivity = this.y2) == null) {
            return;
        }
        if (i == 1) {
            B0(ug7Var);
            return;
        }
        if (i == 2) {
            K0(ug7Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(ug7Var);
                return;
            }
            if (i == 6) {
                yk2.A().b0(MediaController.x().v());
                this.I1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(ug7Var, false, new q20(this, ug7Var, b), false);
                    return;
                }
                if (i == 8) {
                    mia miaVar = new mia(getContext(), true, null, new s20(this, b), null);
                    miaVar.b2 = true;
                    miaVar.T1 = false;
                    miaVar.i2.O(true);
                    miaVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = ztc.w0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = ug7.B0(ug7Var.k);
        if (gl3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (gl3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", ug7Var.f1());
        v18.f(this.a).k(v18.s, new Object[0]);
        launchActivity.u0(new zw1(bundle), false, false);
        dismiss();
    }

    public final void F0(ug7 ug7Var) {
        if (Build.VERSION.SDK_INT <= 28 || g31.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = kj4.C(ug7Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = ug7Var.T0();
        }
        String str = C;
        String str2 = ug7Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !fr1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            kj4.H(this.a);
            str2 = kj4.O(ug7Var.k, false, true).toString();
        }
        String str3 = ug7Var.F0() != null ? ug7Var.F0().mime_type : "";
        MediaController.b0(str2, this.y2, 3, str, str3, new s20(this, b));
    }

    public final void G0(ug7 ug7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 == null) {
            return;
        }
        long j = F0.id;
        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
        tL_account_saveMusic.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = F0.access_hash;
        byte[] bArr = F0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new w20(this, z2, ug7Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        ug7 ug7Var = MediaController.x().y0;
        boolean z2 = false;
        if (ug7Var != null) {
            if (z) {
                h30 h30Var = this.q1;
                int childCount = h30Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = h30Var.getChildAt(i);
                    if (!(childAt instanceof a40) || ((a40) childAt).getMessageObject() != ug7Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.p2.indexOf(ug7Var);
            if (this.n2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = hwa.K0;
                z2 = true;
                ug6 ug6Var = this.r1;
                if (z3) {
                    ug6Var.m0(indexOf);
                    return true;
                }
                ug6Var.m0(this.p2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = j6c.Gj;
            c8Var.setTextColor(j6c.u0(i, this.K0));
            c8Var.setIconColor(j6c.u0(i, this.K0));
        } else {
            int i2 = j6c.y8;
            c8Var.setTextColor(j6c.u0(i2, this.K0));
            c8Var.setIconColor(j6c.u0(i2, this.K0));
        }
    }

    @Override // jz0
    public final int J() {
        c30 c30Var = this.w1;
        if (c30Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return c30Var.getMeasuredHeight() + this.u0;
        }
        int M = cm.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = cm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + cm.m);
    }

    public final void J0(final boolean z) {
        boolean D0 = D0();
        f71 f71Var = this.y1;
        f71 f71Var2 = this.x1;
        if (D0 || this.r2) {
            f71Var2.setVisibility(8);
            f71Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        f71Var2.setVisibility(0);
        f71Var.setVisibility(0);
        ViewPropertyAnimator duration = f71Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        i83 i83Var = i83.h;
        duration.setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: r20
            public final /* synthetic */ z30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                z30 z30Var = this.b;
                switch (b2) {
                    case 0:
                        z30Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        z30Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        f71Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: r20
            public final /* synthetic */ z30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                z30 z30Var = this.b;
                switch (b22) {
                    case 0:
                        z30Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        z30Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r1.exists() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(ug7 ug7Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(ug7Var.k.attachPath)) {
                file = new File(ug7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                kj4.H(this.a);
                file = kj4.O(ug7Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.y2);
                alertDialog$Builder.a.V = on6.M0(R.string.AppName, null);
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                alertDialog$Builder.a.X = on6.M0(2131746824, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(ug7Var.u1());
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    Context context = org.telegram.messenger.a.b;
                    org.telegram.messenger.a.d();
                    intent.putExtra("android.intent.extra.STREAM", FileProvider.c(context, "org.telegram.messenger.beta.provider", file));
                    intent.setFlags(1);
                } catch (Exception unused) {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                }
            } else {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
            }
            this.y2.startActivityForResult(Intent.createChooser(intent, on6.M0(2131745057, null)), 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void L0(boolean z, boolean z2) {
        byte b = 1;
        xf0 xf0Var = this.b2;
        c30 c30Var = this.a2;
        if (z) {
            if (c30Var.getVisibility() == 0 || this.e2) {
                return;
            }
            c30Var.setTag(1);
            p30 p30Var = this.A1;
            xf0Var.setImageBitmap(p30Var.a[p30Var.b ? 1 : 0].getImageReceiver().m());
            this.e2 = true;
            cba.d(new n20(this, b));
            c30Var.setVisibility(0);
            c30Var.animate().alpha(1.0f).setDuration(180L).setListener(new l30(this, (byte) 0)).start();
            xf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (c30Var.getVisibility() != 0) {
            return;
        }
        c30Var.setTag(null);
        if (z2) {
            this.e2 = true;
            c30Var.animate().alpha(0.0f).setDuration(180L).setListener(new l30(this, b)).start();
            xf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            c30Var.setAlpha(0.0f);
            c30Var.setVisibility(4);
            xf0Var.setImageBitmap(null);
            xf0Var.setScaleX(0.9f);
            xf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(a40 a40Var, ug7 ug7Var) {
        byte b = 1;
        y56 J = y56.J(this.c, this.K0, a40Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, on6.M0(2131750541, null), new v20(this, J, ug7Var, b2), !this.r2);
            J.l(R.drawable.msg_shareout, on6.M0(2131745057, null), new v20(this, J, ug7Var, (byte) 4), !this.r2);
            J.b(R.drawable.msg_delete, on6.M0(2131751557, null), new v20(this, ug7Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, on6.M0(2131753902, null), new t20(J, x0(J, ug7Var), b), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, on6.M0(2131750541, null), new v20(this, J, ug7Var, (byte) 6), !this.r2);
            J.l(R.drawable.msg_share, on6.M0(2131745057, null), new v20(this, J, ug7Var, (byte) 7), !this.r2);
            J.l(R.drawable.msg_view_file, on6.M0(2131744940, null), new q20(this, ug7Var, b), ug7Var.f1() > 0);
        }
        J.Y(on6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    @Override // jz0
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 0);
        int i = j6c.xj;
        arrayList.add(new o7c(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.Bj;
        arrayList.add(new o7c(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (n7c) null, j6c.b5));
        arrayList.add(new o7c(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ej));
        int i3 = j6c.q7;
        t7 t7Var = this.N1;
        arrayList.add(new o7c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.r7));
        int i4 = j6c.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i4));
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.Gj));
        int i5 = j6c.y8;
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i5));
        int i6 = j6c.A8;
        arrayList.add(new o7c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new o7c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i4));
        arrayList.add(new o7c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i5));
        arrayList.add(new o7c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i6));
        e30 e30Var = this.C1;
        arrayList.add(new o7c(e30Var, new bi9[]{e30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new o7c(e30Var, new bi9[]{e30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new o7c(e30Var, new bi9[]{e30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = j6c.c6;
        arrayList.add(new o7c(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        arrayList.add(new o7c(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        f30 f30Var = this.D1;
        arrayList.add(new o7c(f30Var, new bi9[]{f30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new o7c(f30Var, new bi9[]{f30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new o7c(f30Var, new bi9[]{f30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new o7c(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        int i8 = j6c.R5;
        arrayList.add(new o7c(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i8));
        arrayList.add(new o7c(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i8));
        arrayList.add(new o7c(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        q30 q30Var = this.B1;
        arrayList.add(new o7c(q30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(q30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        q30 q30Var2 = this.E1;
        arrayList.add(new o7c(q30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(q30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.rj));
        return arrayList;
    }

    public final void N0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            cm.r(o1Var);
            cm.f3(o1Var);
        }
    }

    public final void O0() {
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.w1.getVisibility() == 0 ? cm.M(150.0f) : -cm.M(30.0f))) / 2);
    }

    @Override // jz0
    public final boolean P(float f, float f2) {
        FrameLayout frameLayout = this.H;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (f2 >= childAt.getY() + this.H.getY()) {
                if (f2 <= childAt.getY() + this.H.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.H.getX()) {
                        if (f <= childAt.getX() + this.H.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.t0;
        return f2 < ((float) (top + (drawable != null ? drawable.getBounds().top : 0))) || f < ((float) this.b.getLeft()) || f > ((float) this.b.getRight());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0() {
        Integer num;
        int h;
        float min;
        AnimatorSet animatorSet;
        boolean z;
        h30 h30Var = this.q1;
        if (h30Var.getChildCount() <= 0) {
            int paddingTop = h30Var.getPaddingTop();
            this.s2 = paddingTop;
            h30Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = h30Var.getChildAt(0);
        lm9 lm9Var = (lm9) h30Var.J(childAt);
        int top = childAt instanceof a40 ? childAt.getTop() : childAt.getBottom();
        int M = cm.M(7.0f);
        if (top < cm.M(7.0f) || lm9Var == null || lm9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= cm.M(12.0f);
        o30 o30Var = this.l1;
        Object tag = o30Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                o30Var.setTag(num);
                animatorSet = this.u2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.u2 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.u2 = animatorSet2;
                z = this.m2;
                byte b = 2;
                View view = this.m1;
                if (z) {
                    Property property = View.ALPHA;
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(o30Var, (Property<o30, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o30Var, this.K2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.u2.setDuration(320L);
                this.u2.setInterpolator(i83.h);
                this.u2.addListener(new l30(this, b));
                this.u2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h30Var.getLayoutParams();
            h = fr1.h(11.0f, layoutParams.topMargin - cm.m, top);
            if (this.s2 != h) {
                this.s2 = h;
                h30Var.setTopGlowOffset((h - layoutParams.topMargin) - cm.m);
                this.b.invalidate();
            }
            int M2 = cm.M(13.0f);
            min = this.u0 + ((int) (h30Var.getTranslationY() + ((this.s2 - this.u0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.u0) / (cm.M(4.0f) + M2)) : 1.0f;
            this.F2 = min;
            if (min <= 0.5f && lq2.h(j6c.u0(j6c.b5, this.K0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.E2) {
                this.E2 = z2;
                cm.o3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            o30Var.setTag(num);
            animatorSet = this.u2;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.u2 = animatorSet22;
            z = this.m2;
            byte b2 = 2;
            View view2 = this.m1;
            if (z) {
            }
            this.u2.setDuration(320L);
            this.u2.setInterpolator(i83.h);
            this.u2.addListener(new l30(this, b2));
            this.u2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) h30Var.getLayoutParams();
        h = fr1.h(11.0f, layoutParams2.topMargin - cm.m, top);
        if (this.s2 != h) {
        }
        int M22 = cm.M(13.0f);
        if (this.u0 + ((int) (h30Var.getTranslationY() + ((this.s2 - this.u0) - M22))) < a.getCurrentActionBarHeight()) {
        }
        this.F2 = min;
        if (min <= 0.5f) {
            z2 = true;
        }
        if (z2 == this.E2) {
        }
    }

    public final void Q0(boolean z) {
        if (this.N1 == null) {
            return;
        }
        float f = MediaController.x().u0;
        this.O1.b(z, f);
        this.P1.e(z, f);
        updateColors();
        boolean z2 = this.Q1;
        int i = 0;
        this.Q1 = false;
        while (true) {
            c8[] c8VarArr = this.R1;
            if (i >= c8VarArr.length) {
                return;
            }
            if (z2 || !A0(f, S2[i])) {
                c8 c8Var = c8VarArr[i];
                int i2 = j6c.y8;
                c8Var.d(j6c.u0(i2, this.K0), j6c.u0(i2, this.K0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = j6c.zi;
                c8Var2.d(j6c.u0(i3, this.K0), j6c.u0(i3, this.K0));
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (org.telegram.messenger.MediaController.x().G() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(ug7 ug7Var, boolean z) {
        boolean z2;
        float f;
        int i;
        r30 r30Var = this.L1;
        if (r30Var != null) {
            if (r30Var.x) {
                i = (int) (ug7Var.M0() * r30Var.getProgress());
            } else {
                if (this.A2 >= 0.0f) {
                    int i2 = this.z2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        r30Var.e(z, ug7Var.b0);
                    } else {
                        r30Var.e(z, this.A2);
                    }
                    f = 1.0f;
                    if (!this.i2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                            if (MediaController.x().p0) {
                                f = kj4.H(this.a).u(this.t2, ug7Var.b0);
                            }
                            this.h2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        j7b j7bVar = this.g2;
                        j7bVar.m.i = f * 1000.0f;
                        j7bVar.h();
                    }
                    if (z2) {
                        i = ug7Var.i0;
                    } else {
                        i = (int) (ug7Var.M0() * r30Var.getProgress());
                        ug7Var.i0 = i;
                    }
                }
                z2 = false;
                if (z2) {
                }
                f = 1.0f;
                if (!this.i2) {
                }
                if (f != -1.0f) {
                }
                if (z2) {
                }
            }
            if (this.v2 != i) {
                this.v2 = i;
                this.M1.l(cm.h0(i, false, false), false);
            }
            r30Var.g(ug7Var);
        }
    }

    public final void S0() {
        int i = hwa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = j6c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(j6c.u0(i2, this.K0));
                j6c.F1(t7Var.getBackground(), j6c.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(on6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (hwa.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!hwa.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !hwa.J0 && !hwa.K0) {
            int i3 = j6c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(j6c.u0(i3, this.K0));
            j6c.F1(t7Var.getBackground(), j6c.u0(j6c.c6, this.K0), true);
            t7Var.setContentDescription(on6.M0(2131754781, null));
            return;
        }
        int i4 = j6c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(j6c.u0(i4, this.K0));
        j6c.F1(t7Var.getBackground(), j6c.u0(i4, this.K0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(on6.M0(2131754782, null));
        } else if (hwa.J0) {
            t7Var.setContentDescription(on6.M0(2131744920, null));
        } else {
            t7Var.setContentDescription(on6.M0(2131745630, null));
        }
    }

    public final void T0() {
        I0(this.W1, hwa.J0);
        I0(this.X1, hwa.K0);
        I0(this.V1, hwa.O0 == 1);
        I0(this.U1, hwa.O0 == 2);
    }

    public final void U0() {
        int u0 = j6c.u0(this.m2 ? j6c.U6 : j6c.b5, this.K0);
        if (u0 != this.M2) {
            this.M2 = u0;
            n0(u0);
        }
        int u02 = j6c.u0(j6c.Fj, this.K0);
        e30 e30Var = this.C1;
        if (e30Var != null) {
            e30Var.h(u02, "Triangle 3");
            e30Var.h(u02, "Triangle 4");
            e30Var.h(u02, "Rectangle 4");
        }
        f30 f30Var = this.D1;
        if (f30Var != null) {
            f30Var.h(u02, "Triangle 3");
            f30Var.h(u02, "Triangle 4");
            f30Var.h(u02, "Rectangle 4");
        }
        r30 r30Var = this.L1;
        if (r30Var != null) {
            r30Var.setOuterColor(j6c.u0(j6c.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            int u03 = j6c.u0(!A0(f, 1.0f) ? j6c.zi : j6c.r7, this.K0);
            n6b n6bVar = this.O1;
            if (n6bVar != null) {
                n6bVar.a.u(u03);
                Paint paint = n6bVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            j6c.F1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = j6c.u0(A0(f, S2[i]) ? j6c.zi : j6c.y8, this.K0);
                    c8VarArr[i].d(u04, u04);
                }
                i++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            g30 g30Var = this.I1;
            if (g30Var != null && g30Var.b()) {
                z = true;
            }
            int u05 = j6c.u0(j6c.y8, this.K0);
            int u06 = j6c.u0(j6c.z8, this.K0);
            int i2 = j6c.xi;
            c8Var.f(u05, u06, j6c.u0(i2, this.K0), z);
            this.H1.setSelectorColor((g30Var == null || !g30Var.b()) ? j6c.u0(j6c.c6, this.K0) : j6c.p1(0.1f, j6c.u0(i2, this.K0)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        if (r2.exists() == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(boolean z) {
        File file;
        xf0 xf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        p30 p30Var;
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null) {
            if (!z) {
                this.q2 = null;
                return;
            }
        } else if (ug7Var.N3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = ug7Var == this.q2;
            this.q2 = ug7Var;
            long j = ug7Var.T;
            t7 t7Var = this.F1;
            if (j != 0 || ug7Var.f1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long B0 = ug7.B0(ug7Var.k);
            long j2 = ug7Var.F0() != null ? ug7Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && ep7.s1(this.a).E2(B0)) || ep7.s1(this.a).E2(ug7.B0(ug7Var.k)) || ug7Var.k.noforwards;
            if (z3 != this.r2) {
                this.r2 = z3;
                c30 c30Var = this.w1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c30Var.getLayoutParams();
                layoutParams.height = cm.M(((z3 || D0()) ? 0 : 52) + v18.I2);
                c30Var.setLayoutParams(layoutParams);
                View view = this.n1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = cm.M(v18.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                t7Var.u(1);
                t7Var.u(2);
                t7Var.u(5);
                t7Var.u(6);
                t7Var.setAdditionalYOffset(-cm.M(16.0f));
            } else {
                t7Var.S(1);
                t7Var.S(2);
                t7Var.S(5);
                t7Var.setAdditionalYOffset(-cm.M(197.0f));
            }
            String str2 = ug7Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(ug7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                kj4.H(this.a);
                file = kj4.O(ug7Var.k, false, true);
            }
            Object[] objArr2 = hwa.w0 && ((int) ug7.B0(ug7Var.k)) != 0 && ug7Var.N3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Y1;
            r30 r30Var = this.L1;
            kg6 kg6Var = this.K1;
            if (exists || objArr2 == true) {
                bw3.q(this.a).v(this);
                kg6Var.setVisibility(4);
                r30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String T0 = ug7Var.T0();
                bw3.q(this.a).a(T0, null, this);
                Float s = py5.z().s(T0);
                kg6Var.a(false, s != null ? s.floatValue() : 0.0f);
                kg6Var.setVisibility(0);
                r30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(ug7Var, !z2);
            p30 p30Var2 = this.A1;
            xf0 xf0Var2 = !z2 ? p30Var2.a[!p30Var2.b ? 1 : 0] : p30Var2.a[p30Var2.b ? 1 : 0];
            y10 y10Var = MediaController.x().H0;
            if (!z2) {
                AnimatorSet animatorSet = p30Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                p30Var2.c = new AnimatorSet();
                boolean z4 = p30Var2.b;
                boolean z5 = !z4;
                p30Var2.b = z5;
                xf0[] xf0VarArr = p30Var2.a;
                xf0 xf0Var3 = xf0VarArr[z4 ? 1 : 0];
                xf0 xf0Var4 = xf0VarArr[z5 ? 1 : 0];
                boolean A = xf0Var3.getImageReceiver().A();
                xf0Var4.setAlpha(A ? 1.0f : 0.0f);
                xf0Var4.setScaleX(0.8f);
                xf0Var4.setScaleY(0.8f);
                xf0Var4.setVisibility(0);
                if (A) {
                    xf0Var3.bringToFront();
                } else {
                    xf0Var3.setVisibility(8);
                    xf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(i83.g);
                ofFloat.addUpdateListener(new u30(objArr == true ? 1 : 0, xf0Var4, A));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(xf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(i83.i);
                    ofFloat2.addUpdateListener(new gl(xf0Var3, xf0Var4, b));
                    ofFloat2.addListener(new g0(xf0Var3, (byte) 16));
                    p30Var = p30Var2;
                    p30Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    p30Var = p30Var2;
                    p30Var.c.play(ofFloat);
                }
                p30Var.c.start();
            }
            if (y10Var == null || (bitmap = y10Var.o) == null) {
                this.t2 = kj4.s(null, ug7Var.F0());
                this.i2 = false;
                String u0 = ug7Var.u0(false);
                qy5 C0 = C0(ug7Var);
                if (TextUtils.isEmpty(u0)) {
                    xf0Var = xf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        xf0Var.h(1, 0L, null, C0, ug7Var, null, null, null);
                    } else {
                        str = null;
                        xf0Var.setImageDrawable(null);
                        xf0Var.invalidate();
                    }
                } else {
                    qy5 g = qy5.g(u0);
                    xf0Var = xf0Var2;
                    imageView = imageView2;
                    i = 8;
                    xf0Var.h(1, 0L, g, C0, ug7Var, null, null, null);
                }
                str = null;
                xf0Var.invalidate();
            } else {
                xf0Var2.setImageBitmap(bitmap);
                this.t2 = null;
                this.i2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.x().G();
            zu8 zu8Var = this.Z1;
            if (G) {
                zu8Var.a(false, true);
                imageView.setContentDescription(on6.M0(2131754925, str));
            } else {
                zu8Var.a(true, true);
                imageView.setContentDescription(on6.M0(2131754926, str));
            }
            String z1 = ug7Var.z1(true);
            String x1 = ug7Var.x1(true);
            this.B1.setText(z1);
            this.E1.setText(x1);
            yo7 G1 = ep7.s1(this.a).G1();
            this.x1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int M0 = (int) ug7Var.M0();
            this.w2 = M0;
            TextView textView = this.S1;
            if (textView != null) {
                textView.setText(M0 != 0 ? cm.h0(M0, false, false) : "-:--");
            }
            t7 t7Var2 = this.N1;
            if (M0 > 600) {
                t7Var2.setVisibility(0);
            } else {
                t7Var2.setVisibility(i);
            }
            if (z2) {
                return;
            }
            MediaController x = MediaController.x();
            ArrayList arrayList = x.V0;
            if (arrayList.size() > 1) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = x.Y0;
                int i3 = i2 + 1;
                int i4 = i2 - 1;
                if (i3 >= arrayList.size()) {
                    i3 = 0;
                }
                if (i3 <= -1) {
                    i3 = arrayList.size() - 1;
                }
                if (i4 <= -1) {
                    i4 = arrayList.size() - 1;
                }
                if (i4 >= arrayList.size()) {
                    i4 = 0;
                }
                arrayList2.add((ug7) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((ug7) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ug7 ug7Var2 = (ug7) arrayList2.get(i5);
                    qy5 C02 = C0(ug7Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            py5 z6 = py5.z();
                            z6.s.b(new tx5(z6, C02.g, (byte) 4));
                        } else {
                            kj4.H(this.a).X(C02, ug7Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // jz0
    public final boolean c0(View view) {
        c30 c30Var = this.a2;
        if (view != c30Var) {
            return false;
        }
        c30Var.layout(0, 0, c30Var.getMeasuredWidth(), c30Var.getMeasuredHeight());
        return true;
    }

    @Override // jz0
    public final boolean d0(View view) {
        c30 c30Var = this.a2;
        if (view != c30Var) {
            return false;
        }
        az0 az0Var = this.c;
        c30Var.measure(View.MeasureSpec.makeMeasureSpec(az0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(az0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a40 a40Var;
        ug7 messageObject;
        a40 a40Var2;
        ug7 messageObject2;
        ug7 ug7Var;
        int i3 = v18.j2;
        int i4 = v18.h2;
        int i5 = v18.i2;
        h30 h30Var = this.q1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = h30Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = h30Var.getChildAt(i6);
                    if ((childAt instanceof a40) && (messageObject = (a40Var = (a40) childAt).getMessageObject()) != null && (ug7.W4(messageObject.k) || messageObject.N3())) {
                        a40Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.x().y0 != null) {
                    if (MediaController.x().G()) {
                        N0();
                    } else if (this.z2 == 1 && this.A2 != -1.0f) {
                        o1 o1Var = this.G2;
                        cm.r(o1Var);
                        this.D2 = 0L;
                        o1Var.run();
                        this.A2 = -1.0f;
                    }
                }
            } else {
                if (((ug7) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = h30Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = h30Var.getChildAt(i7);
                    if ((childAt2 instanceof a40) && (messageObject2 = (a40Var2 = (a40) childAt2).getMessageObject()) != null && (ug7.W4(messageObject2.k) || messageObject2.N3())) {
                        a40Var2.b(false, true);
                    }
                }
            }
            rk2 rk2Var = this.G1;
            if (rk2Var != null) {
                rk2Var.a(hp.w());
                return;
            }
            return;
        }
        if (i == v18.g2) {
            ug7 ug7Var2 = MediaController.x().y0;
            if (ug7Var2 == null || !ug7Var2.N3()) {
                return;
            }
            R0(ug7Var2, false);
            return;
        }
        if (i == v18.O4) {
            Q0(true);
            return;
        }
        int i8 = v18.M0;
        y30 y30Var = this.s1;
        if (i == i8) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            y30Var.f();
            return;
        }
        if (i == v18.N0) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            y30Var.f();
            if (hwa.K0) {
                h30Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                ug6 ug6Var = this.r1;
                ug6Var.K0();
                int M0 = ug6Var.M0();
                if (M0 != -1) {
                    View m = ug6Var.m(M0);
                    ug6Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.a2) {
            if (((String) objArr[0]).equals(this.t2)) {
                V0(false);
                this.i2 = true;
                return;
            }
            return;
        }
        if (i != v18.Z1) {
            if (i == v18.Y3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.t2) || (ug7Var = MediaController.x().y0) == null) {
            return;
        }
        if (!this.i2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                r13 = MediaController.x().p0 ? kj4.H(this.a).u(this.t2, ug7Var.b0) : 1.0f;
                this.h2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            j7b j7bVar = this.g2;
            j7bVar.m.i = r13 * 1000.0f;
            j7bVar.h();
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        v18.f(this.a).n(this, v18.h2);
        v18.f(this.a).n(this, v18.i2);
        v18.f(this.a).n(this, v18.j2);
        v18.f(this.a).n(this, v18.g2);
        v18.f(this.a).n(this, v18.a2);
        v18.f(this.a).n(this, v18.Z1);
        v18.f(this.a).n(this, v18.M0);
        v18.f(this.a).n(this, v18.N0);
        v18.f(this.a).n(this, v18.Y3);
        v18.e().n(this, v18.O4);
        bw3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override // zv3
    public final int getObserverTag() {
        return this.x2;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                y0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && lq2.h(j6c.u0(j6c.b5, this.K0)) > 0.699999988079071d;
                if (z != this.E2) {
                    this.E2 = z;
                    cm.o3(this, z);
                }
            }
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        o30 o30Var = this.l1;
        if (o30Var != null && o30Var.r0) {
            o30Var.r(true);
        } else if (this.a2.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.N1;
        if (t7Var != null) {
            int u0 = j6c.u0(!A0(MediaController.x().u0, 1.0f) ? j6c.zi : j6c.r7, this.K0);
            n6b n6bVar = this.O1;
            if (n6bVar != null) {
                n6bVar.a.u(u0);
                Paint paint = n6bVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(j6c.c0(u0 & 436207615, 1, cm.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            g30 g30Var = this.I1;
            boolean z = g30Var != null && g30Var.b();
            int u02 = j6c.u0(j6c.y8, this.K0);
            int u03 = j6c.u0(j6c.z8, this.K0);
            int i = j6c.xi;
            c8Var.f(u02, u03, j6c.u0(i, this.K0), z);
            this.H1.setSelectorColor((g30Var == null || !g30Var.b()) ? j6c.u0(j6c.c6, this.K0) : j6c.p1(0.1f, j6c.u0(i, this.K0)));
        }
    }

    @Override // jz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.Aj));
        hashSet.add(Integer.valueOf(j6c.Ej));
        hashSet.add(Integer.valueOf(j6c.Dj));
        hashSet.add(Integer.valueOf(j6c.Td));
        hashSet.add(Integer.valueOf(j6c.Ud));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.gd));
        hashSet.add(Integer.valueOf(j6c.fd));
        hashSet.add(Integer.valueOf(j6c.Ue));
        hashSet.add(Integer.valueOf(j6c.yc));
        hashSet.add(Integer.valueOf(j6c.Te));
    }

    public final y56 x0(y56 y56Var, ug7 ug7Var) {
        yo7 G1 = ep7.s1(this.a).G1();
        TLRPC.Document F0 = ug7Var.F0();
        long j = F0 != null ? F0.id : 0L;
        y56 M = y56Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(y56Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, on6.M0(2131753899, null), new v20(this, ug7Var, y56Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, on6.M0(2131753896, null), new v20(this, ug7Var, y56Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, on6.M0(2131753900, null), new v20(this, ug7Var, y56Var, (byte) 2), false);
        M.k();
        M.p(12, cm.M(200.0f), on6.M0(2131753901, null));
        return M;
    }

    public final void y0() {
        t7 t7Var = this.T1;
        int u0 = j6c.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = j6c.u0(j6c.Fj, this.K0);
        int u03 = j6c.u0(j6c.c6, this.K0);
        if (!this.N2 || u0 != this.O2) {
            this.O2 = u0;
            t7Var.setIconColor(u0);
        }
        boolean z = this.N2;
        t7 t7Var2 = this.F1;
        if (!z || u02 != this.P2) {
            this.P2 = u02;
            t7Var2.setIconColor(u02);
        }
        if (!this.N2 || u03 != this.Q2) {
            this.Q2 = u03;
            j6c.F1(t7Var.getBackground(), u03, true);
            j6c.F1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(j6c.u0(j6c.Ej, this.K0));
        T0();
        int i = j6c.A8;
        t7Var.I(j6c.u0(i, this.K0));
        int i2 = j6c.y8;
        t7Var2.O(j6c.u0(i2, this.K0), false);
        t7Var2.O(j6c.u0(i2, this.K0), true);
        t7Var2.I(j6c.u0(i, this.K0));
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }

    @Override // zv3
    public final void F(boolean z) {
    }

    @Override // zv3
    public final void S(String str) {
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
