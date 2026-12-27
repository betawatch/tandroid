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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y40 extends d01 implements m28, zw3 {
    public static y40 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final o40 A1;
    public float A2;
    public final p40 B1;
    public int B2;
    public final d40 C1;
    public long C2;
    public final e40 D1;
    public long D2;
    public final p40 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final kl2 G1;
    public final o1 G2;
    public c8 H1;
    public j40 H2;
    public final f40 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final kh6 K1;
    public final l40 K2;
    public final q40 L1;
    public ValueAnimator L2;
    public final j4b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final d7b O1;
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
    public final hv8 Z1;
    public final b40 a2;
    public final vg0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final a8b g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final n40 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public rp7 o2;
    public boolean p1;
    public ArrayList p2;
    public final g40 q1;
    public hh7 q2;
    public final vh6 r1;
    public boolean r2;
    public final x40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final b40 w1;
    public int w2;
    public final y71 x1;
    public final int x2;
    public final y71 y1;
    public final LaunchActivity y2;
    public final c76 z1;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y40(Activity activity, final bqd bqdVar) {
        super(1, bqdVar, (Context) activity, true);
        int i;
        s6 s6Var;
        TLRPC.User b2;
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
        this.K2 = new l40(this);
        this.n = true;
        D();
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            i = hh7Var.K1;
            this.a = i;
        } else {
            i = aee.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = bx3.q(i).k();
        q28.f(this.a).b(this, q28.h2);
        q28.f(this.a).b(this, q28.i2);
        q28.f(this.a).b(this, q28.j2);
        q28.f(this.a).b(this, q28.g2);
        q28.f(this.a).b(this, q28.a2);
        q28.f(this.a).b(this, q28.Z1);
        q28.f(this.a).b(this, q28.M0);
        q28.f(this.a).b(this, q28.N0);
        q28.f(this.a).b(this, q28.b4);
        q28.e().b(this, q28.S4);
        m40 m40Var = new m40(this, activity);
        this.b = m40Var;
        final byte b3 = 0;
        m40Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        n40 n40Var = new n40(this, activity, bqdVar, b3);
        this.l1 = n40Var;
        n40Var.setBackgroundColor(0);
        n40Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = fqd.xj;
        hrd.l(n40Var, 1, i3, bqdVar);
        hrd.l(n40Var, 3, fqd.wj, bqdVar);
        hrd.l(n40Var, 5, i3, bqdVar);
        hrd.l(n40Var, 6, fqd.yj, bqdVar);
        n40Var.setOccupyStatusBar(true);
        s6 y = n40Var.y();
        y.setLayoutParams(hyg.e(-1, -1, q28.D1));
        View view = new View(activity);
        this.k1 = view;
        hrd.h(fqd.b5, bqdVar, view);
        n40Var.addView(view, 0, hyg.e(-1, -1, q28.D1));
        view.setAlpha(0.0f);
        n40Var.setAlpha(0.0f);
        n40Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.n1 = view3;
        hrd.h(fqd.P5, bqdVar, view3);
        b40 b40Var = new b40(this, activity, (byte) 2);
        this.w1 = b40Var;
        o40 o40Var = new o40(this, activity);
        this.A1 = o40Var;
        b40Var.addView(o40Var, hyg.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        p40 p40Var = new p40(this, activity, activity, b3);
        this.B1 = p40Var;
        b40Var.addView(p40Var, hyg.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        p40 p40Var2 = new p40(this, activity, activity, b);
        this.E1 = p40Var2;
        b40Var.addView(p40Var2, hyg.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        q40 q40Var = new q40(this, activity, bqdVar);
        this.L1 = q40Var;
        q40Var.setLineWidth(4);
        q40Var.setDelegate(new h3a((Object) this, (byte) 7));
        q40Var.setReportChanges(true);
        b40Var.addView(q40Var, hyg.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        a8b a8bVar = new a8b(new lt4(0.0f));
        b8b b8bVar = new b8b();
        b8bVar.b(750.0f);
        b8bVar.a(1.0f);
        a8bVar.m = b8bVar;
        a8bVar.b(new y30(this, b3));
        this.g2 = a8bVar;
        kh6 kh6Var = new kh6(activity);
        this.K1 = kh6Var;
        kh6Var.setVisibility(4);
        hrd.h(fqd.Cj, bqdVar, kh6Var);
        kh6Var.setProgressColor(fqd.u0(fqd.Ej, this.K0));
        b40Var.addView(kh6Var, hyg.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        j4b j4bVar = new j4b(activity);
        this.M1 = j4bVar;
        j4bVar.setTextSize(12);
        j4bVar.l("0:00", false);
        int i4 = fqd.Bj;
        hrd.W(j4bVar, i4, bqdVar);
        j4bVar.setImportantForAccessibility(2);
        b40Var.addView(j4bVar, hyg.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        hrd.X(textView, i4, bqdVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        b40Var.addView(textView, hyg.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, fqd.u0(i4, this.K0), false, bqdVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-an.M(224.0f));
        t7Var.setContentDescription(oo6.M0(2131754800, null));
        t7Var.setDelegate(new l30(this, b3));
        d7b d7bVar = new d7b();
        this.O1 = d7bVar;
        t7Var.setIcon(d7bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), bqdVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new m30(this, b3));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, oo6.M0(2131744719, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, oo6.M0(2131744720, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, oo6.M0(2131744721, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, oo6.M0(2131744723, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, oo6.M0(2131744717, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, oo6.M0(2131744718, null));
        if (an.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(an.M(8.0f));
        t7Var.setAdditionalYOffset(-an.M(400.0f));
        t7Var.setShowedFromBottom(true);
        b40Var.addView(t7Var, hyg.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, bqdVar, b));
        R0(false);
        b40 b40Var2 = new b40(this, activity, b3);
        b40Var.addView(b40Var2, hyg.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, bqdVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-an.M(166.0f));
        int i5 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i5, this.K0), 1, an.M(18.0f));
        drd M = hrd.M(i5);
        t7Var2.setBackground(d0);
        hrd.j(t7Var2, d0, null, M, bqdVar);
        b40Var2.addView(t7Var2, hyg.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: n30
            public final /* synthetic */ y40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b4 = b3;
                y40 y40Var = this.b;
                switch (b4) {
                    case 0:
                        y40Var.U0();
                        y40Var.T1.U(null, null);
                        break;
                    default:
                        f40 f40Var = y40Var.I1;
                        hh7 hh7Var2 = MediaController.x().y0;
                        if (hh7Var2 != null) {
                            char c = 1;
                            w66 J = w66.J(y40Var.c, y40Var.K0, view4, true);
                            w66 z0 = y40Var.z0(J, hh7Var2);
                            byte b5 = 0;
                            if (!y40Var.E0()) {
                                J.l(R.drawable.msg_stories_save, oo6.M0(2131753870, null), new s30(J, z0, b5), !y40Var.r2);
                                if (!y40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, oo6.M0(2131750505, null), new t30(y40Var, J, b5), !y40Var.r2);
                            J.l(R.drawable.msg_shareout, oo6.M0(2131745015, null), new t30(y40Var, J, c == true ? 1 : 0), !y40Var.r2);
                            J.l(R.drawable.msg_message, oo6.M0(2131744898, null), new t30(y40Var, J, (byte) 2), hh7Var2.i1() > 0);
                            if (y40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                y40Var.H1 = c8Var;
                                c8Var.k(oo6.M0(2131743038, null), R.drawable.menu_video_chromecast, null);
                                y40Var.H1.setOnClickListener(new s(y40Var, J, (byte) 20));
                                an.F2(f40Var);
                                y40Var.H1.addView(f40Var, 0, hyg.c(-1.0f, -1));
                                y40Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new t30(y40Var, J, (byte) 3), oo6.M0(2131746209, null), y40Var.E0(), true);
                            J.a0(an.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.U1 = t7Var2.e(3, R.drawable.player_new_repeatone, oo6.M0(2131745835, null));
        this.V1 = t7Var2.e(4, R.drawable.player_new_repeatall, oo6.M0(2131745838, null));
        t7Var2.a(-1).getLayoutParams().height = an.M(4.0f);
        this.W1 = t7Var2.e(2, R.drawable.player_new_shuffle, oo6.M0(2131744878, null));
        t7Var2.a(-1).getLayoutParams().height = an.M(4.0f);
        this.X1 = t7Var2.e(1, R.drawable.player_new_order, oo6.M0(2131745588, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new l30(this, b));
        int i6 = fqd.Fj;
        int u0 = fqd.u0(i6, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        d40 d40Var = new d40(this, activity, scaledTouchSlop);
        this.C1 = d40Var;
        viewArr[1] = d40Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        d40Var.setScaleType(scaleType);
        d40Var.f(R.raw.player_prev, 20, 20, null);
        d40Var.h(u0, "Triangle 3");
        d40Var.h(u0, "Triangle 4");
        d40Var.h(u0, "Rectangle 4");
        f3a d02 = fqd.d0(fqd.u0(i5, this.K0), 1, an.M(22.0f));
        drd M2 = hrd.M(i5);
        d40Var.setBackground(d02);
        hrd.j(d40Var, d02, null, M2, bqdVar);
        b40Var2.addView(d40Var, hyg.e(48, 48, 51));
        d40Var.setContentDescription(oo6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        hv8 hv8Var = new hv8(28);
        this.Z1 = hv8Var;
        imageView.setImageDrawable(hv8Var);
        hv8Var.a(!MediaController.x().G(), false);
        hrd.s(imageView, i6, bqdVar, PorterDuff.Mode.MULTIPLY);
        f3a d03 = fqd.d0(fqd.u0(i5, this.K0), 1, an.M(24.0f));
        drd M3 = hrd.M(i5);
        imageView.setBackground(d03);
        hrd.j(imageView, d03, null, M3, bqdVar);
        b40Var2.addView(imageView, hyg.e(48, 48, 51));
        imageView.setOnClickListener(new o30((byte) 0));
        e40 e40Var = new e40(this, activity, scaledTouchSlop);
        this.D1 = e40Var;
        viewArr[3] = e40Var;
        e40Var.setScaleType(scaleType);
        e40Var.f(R.raw.player_prev, 20, 20, null);
        e40Var.h(u0, "Triangle 3");
        e40Var.h(u0, "Triangle 4");
        e40Var.h(u0, "Rectangle 4");
        e40Var.setRotation(180.0f);
        f3a d04 = fqd.d0(fqd.u0(i5, this.K0), 1, an.M(22.0f));
        drd M4 = hrd.M(i5);
        e40Var.setBackground(d04);
        hrd.j(e40Var, d04, null, M4, bqdVar);
        b40Var2.addView(e40Var, hyg.e(48, 48, 51));
        e40Var.setContentDescription(oo6.M0(2131747819, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, bqdVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        kl2 kl2Var = new kl2(activity, R.drawable.ic_ab_other, bqdVar);
        this.G1 = kl2Var;
        t7Var3.setIcon(kl2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-an.M(197.0f));
        final byte b4 = 1;
        f3a d05 = fqd.d0(fqd.u0(i5, this.K0), 1, an.M(18.0f));
        drd M5 = hrd.M(i5);
        t7Var3.setBackground(d05);
        hrd.j(t7Var3, d05, null, M5, bqdVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: n30
            public final /* synthetic */ y40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b42 = b4;
                y40 y40Var = this.b;
                switch (b42) {
                    case 0:
                        y40Var.U0();
                        y40Var.T1.U(null, null);
                        break;
                    default:
                        f40 f40Var = y40Var.I1;
                        hh7 hh7Var2 = MediaController.x().y0;
                        if (hh7Var2 != null) {
                            char c = 1;
                            w66 J = w66.J(y40Var.c, y40Var.K0, view4, true);
                            w66 z0 = y40Var.z0(J, hh7Var2);
                            byte b5 = 0;
                            if (!y40Var.E0()) {
                                J.l(R.drawable.msg_stories_save, oo6.M0(2131753870, null), new s30(J, z0, b5), !y40Var.r2);
                                if (!y40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, oo6.M0(2131750505, null), new t30(y40Var, J, b5), !y40Var.r2);
                            J.l(R.drawable.msg_shareout, oo6.M0(2131745015, null), new t30(y40Var, J, c == true ? 1 : 0), !y40Var.r2);
                            J.l(R.drawable.msg_message, oo6.M0(2131744898, null), new t30(y40Var, J, (byte) 2), hh7Var2.i1() > 0);
                            if (y40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                y40Var.H1 = c8Var;
                                c8Var.k(oo6.M0(2131743038, null), R.drawable.menu_video_chromecast, null);
                                y40Var.H1.setOnClickListener(new s(y40Var, J, (byte) 20));
                                an.F2(f40Var);
                                y40Var.H1.addView(f40Var, 0, hyg.c(-1.0f, -1));
                                y40Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new t30(y40Var, J, (byte) 3), oo6.M0(2131746209, null), y40Var.E0(), true);
                            J.a0(an.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        b40Var2.addView(t7Var3, hyg.e(48, 48, 51));
        f40 f40Var = new f40(this, activity, (byte) 0);
        this.I1 = f40Var;
        this.J1 = true;
        try {
            f40Var.setRouteSelector(gg1.c(activity).a());
        } catch (Exception e) {
            lk4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        kl2 kl2Var2 = this.G1;
        if (kl2Var2 != null) {
            kl2Var2.a(fq.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new l30(this, (byte) 2));
        this.F1.setContentDescription(oo6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, hyg.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        hrd.s(imageView2, fqd.Q5, bqdVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, hyg.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i8 = fqd.R5;
        hrd.X(textView2, i8, bqdVar);
        textView2.setGravity(17);
        textView2.setText(oo6.M0(2131747812, null));
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        linearLayout.addView(textView2, hyg.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        hrd.X(textView3, i8, bqdVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        linearLayout.addView(textView3, hyg.t(-2, -2, 17, 0, 6, 0, 0));
        g40 g40Var = new g40(this, activity);
        this.q1 = g40Var;
        g40Var.setClipToPadding(false);
        getContext();
        vh6 vh6Var = new vh6(1, false);
        this.r1 = vh6Var;
        g40Var.setLayoutManager(vh6Var);
        g40Var.setHorizontalScrollBarEnabled(false);
        g40Var.setVerticalScrollBarEnabled(false);
        this.b.addView(g40Var, hyg.e(-1, -1, 51));
        x40 x40Var = new x40(this, activity);
        this.s1 = x40Var;
        g40Var.setAdapter(x40Var);
        hrd.l(g40Var, 21, fqd.u5, bqdVar);
        g40Var.setOnItemClickListener(new m5((byte) 1));
        g40Var.setOnItemLongClickListener(new l30(this, (byte) 3));
        g40Var.setOnScrollListener(new x(this, (byte) 6));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        this.x1 = y71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b5 = 0;
        spannableStringBuilder.setSpan(new gr2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131753878, null));
        y71Var.setText(spannableStringBuilder);
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: a40
            public final /* synthetic */ y40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b6 = b5;
                bqd bqdVar2 = bqdVar;
                y40 y40Var = this.b;
                switch (b6) {
                    case 0:
                        hh7 hh7Var2 = MediaController.x().y0;
                        if (hh7Var2 != null && y40Var.y2 != null) {
                            y40Var.H0(hh7Var2, true, new wd((byte) 10), false);
                            y40Var.K0(true);
                            rw2.v(null, 2131753866, new w51((FrameLayout) y40Var.b, bqdVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        hh7 hh7Var3 = MediaController.x().y0;
                        if (hh7Var3 != null && y40Var.y2 != null) {
                            y40Var.H0(hh7Var3, false, new wd((byte) 10), false);
                            y40Var.K0(false);
                            rw2.v(null, 2131753865, new w51((FrameLayout) y40Var.b, bqdVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(y71Var, hyg.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b6 = 1;
        y71 y71Var2 = new y71(bqdVar, activity, true);
        y71Var2.setRoundRadius(24);
        y71Var2.e();
        this.y1 = y71Var2;
        y71Var2.setText(oo6.M0(2131753871, null));
        y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: a40
            public final /* synthetic */ y40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b62 = b6;
                bqd bqdVar2 = bqdVar;
                y40 y40Var = this.b;
                switch (b62) {
                    case 0:
                        hh7 hh7Var2 = MediaController.x().y0;
                        if (hh7Var2 != null && y40Var.y2 != null) {
                            y40Var.H0(hh7Var2, true, new wd((byte) 10), false);
                            y40Var.K0(true);
                            rw2.v(null, 2131753866, new w51((FrameLayout) y40Var.b, bqdVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        hh7 hh7Var3 = MediaController.x().y0;
                        if (hh7Var3 != null && y40Var.y2 != null) {
                            y40Var.H0(hh7Var3, false, new wd((byte) 10), false);
                            y40Var.K0(false);
                            rw2.v(null, 2131753865, new w51((FrameLayout) y40Var.b, bqdVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(y71Var2, hyg.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        rp7 rp7Var = MediaController.x().U0;
        this.o2 = rp7Var;
        boolean z = rp7Var != null;
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            s6Var = y;
            this.c2 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = y;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new h40(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(oo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(oo6.M0(2131745398, null));
        int i9 = fqd.xj;
        hrd.X(searchField, i9, bqdVar);
        hrd.D(searchField, fqd.Bj, bqdVar);
        hrd.l(searchField, 30, i9, bqdVar);
        if (z) {
            g40Var.z1();
            p0(fqd.u0(fqd.U6, bqdVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            l40 l40Var = this.K2;
            n40 n40Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            l40Var.getClass();
            l40Var.a(n40Var2, valueOf);
        }
        boolean z2 = this.p2.size() > 1;
        x40Var.h = z2;
        if (z2) {
            g40Var.setVisibility(0);
            g40Var.setTranslationY(0.0f);
        } else {
            g40Var.setVisibility(8);
            g40Var.setTranslationY(an.q.y);
        }
        x40Var.f();
        this.l1.setTitle(oo6.M0(2131753905, null));
        rp7 rp7Var2 = this.o2;
        if (rp7Var2 != null) {
            long j = rp7Var2.b;
            long e2 = aee.h(this.a).e();
            n40 n40Var3 = this.l1;
            if (j == e2) {
                n40Var3.setTitle(oo6.M0(2131746207, null));
            } else {
                n40Var3.setTitle(oo6.a0(null, null, 2131746208, cm3.s(this.o2.b)));
            }
        } else if (hh7Var != null && MediaController.x().G0 == null) {
            long E0 = hh7.E0(hh7Var.k);
            boolean B = cm3.B(E0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = wp7.w1(i10).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = wp7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(a03.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == aee.h(i10).e()) {
                long W1 = hh7Var.W1();
                n40 n40Var4 = this.l1;
                if (W1 == 2666000) {
                    n40Var4.setTitle(oo6.M0(2131754205, null));
                } else {
                    n40Var4.setTitle(oo6.M0(2131745463, null));
                }
            } else {
                boolean D = cm3.D(E0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User b22 = wp7.w1(i11).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(a03.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    TLRPC.Chat O0 = wp7.w1(i11).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            y71Var.setVisibility(8);
            y71Var2.setVisibility(8);
            c76 c76Var = new c76(new i40(this, (byte) 0));
            this.z1 = c76Var;
            c76Var.h(g40Var);
        }
        this.b.addView(this.w1, hyg.e(-1, ((E0() || this.r2) ? 0 : 52) + q28.I2, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, an.i1(), 83));
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).height = an.M(((E0() || this.r2) ? 0 : 52) + q28.I2);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = an.M(q28.I2 + ((E0() || this.r2) ? 0 : 52));
        this.b.addView(this.m1, hyg.c(3.0f, -1));
        this.b.addView(this.l1);
        b40 b40Var3 = new b40(this, activity, (byte) 1);
        this.a2 = b40Var3;
        b40Var3.setAlpha(0.0f);
        b40Var3.setVisibility(4);
        this.c.addView(b40Var3);
        vg0 vg0Var = new vg0(activity);
        this.b2 = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setRoundRadius(an.M(8.0f));
        vg0Var.setScaleX(0.9f);
        vg0Var.setScaleY(0.9f);
        b40Var3.addView(vg0Var, hyg.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && x40Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        P0();
    }

    public static boolean B0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static mz5 D0(hh7 hh7Var) {
        TLRPC.Document I0 = hh7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? gk4.y(I0.thumbs, 360, false, null, false) : null;
        if (!(y instanceof TLRPC.TL_photoSize) && !(y instanceof TLRPC.TL_photoSizeProgressive)) {
            y = null;
        }
        if (y != null) {
            return mz5.c(y, I0);
        }
        String v0 = hh7Var.v0(true);
        if (v0 != null) {
            return mz5.g(v0);
        }
        return null;
    }

    public final void A0() {
        t7 t7Var = this.T1;
        int u0 = fqd.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = fqd.u0(fqd.Fj, this.K0);
        int u03 = fqd.u0(fqd.c6, this.K0);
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
            fqd.G1(t7Var.getBackground(), u03, true);
            fqd.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(fqd.u0(fqd.Ej, this.K0));
        U0();
        int i = fqd.A8;
        t7Var.I(fqd.u0(i, this.K0));
        int i2 = fqd.y8;
        t7Var2.O(fqd.u0(i2, this.K0), false);
        t7Var2.O(fqd.u0(i2, this.K0), true);
        t7Var2.I(fqd.u0(i, this.K0));
    }

    public final void C0(hh7 hh7Var) {
        ArrayList s;
        TLRPC.TL_document tL_document;
        int i = aee.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = jl4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        yp3 yp3Var = new yp3(k);
        if (hh7Var.i1() >= 0) {
            s = cz6.s(hh7Var);
            tL_document = null;
        } else {
            if (!(hh7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) hh7Var.I0();
            s = null;
        }
        yp3Var.H2 = new mv((Object) this, (Object) s, (Object) tL_document, (Object) hh7Var, (byte) 1);
        launchActivity.u0(yp3Var);
        dismiss();
    }

    public final boolean E0() {
        rp7 rp7Var = this.o2;
        return rp7Var != null && rp7Var.b == aee.h(this.a).e();
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null || (launchActivity = this.y2) == null) {
            return;
        }
        if (i == 1) {
            C0(hh7Var);
            return;
        }
        if (i == 2) {
            L0(hh7Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                G0(hh7Var);
                return;
            }
            if (i == 6) {
                rl2.R().a0(MediaController.x().v());
                this.I1.performClick();
                return;
            } else {
                if (i == 7) {
                    H0(hh7Var, false, new p30(this, hh7Var, b), false);
                    return;
                }
                if (i == 8) {
                    uia uiaVar = new uia(getContext(), true, null, new r30(this, b), null);
                    uiaVar.b2 = true;
                    uiaVar.T1 = false;
                    uiaVar.i2.O(true);
                    uiaVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = aee.w0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.P0(i3);
        }
        Bundle bundle = new Bundle();
        long E0 = hh7.E0(hh7Var.k);
        if (cm3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (cm3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", hh7Var.i1());
        q28.f(this.a).k(q28.s, new Object[0]);
        launchActivity.v0(new qx1(bundle), false, false);
        dismiss();
    }

    public final void G0(hh7 hh7Var) {
        if (Build.VERSION.SDK_INT <= 28 || z31.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = gk4.D(hh7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = hh7Var.W0();
        }
        String str = D;
        String str2 = hh7Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !wr1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            gk4.I(this.a);
            str2 = gk4.P(hh7Var.k, false, true).toString();
        }
        String str3 = hh7Var.I0() != null ? hh7Var.I0().mime_type : "";
        MediaController.b0(str2, this.y2, 3, str, str3, new r30(this, b));
    }

    public final void H0(hh7 hh7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = hh7Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        osc oscVar = new osc();
        oscVar.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        oscVar.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(oscVar, new v30(this, z2, hh7Var, z, runnable, j, I0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(boolean z) {
        hh7 hh7Var = MediaController.x().y0;
        boolean z2 = false;
        if (hh7Var != null) {
            if (z) {
                g40 g40Var = this.q1;
                int childCount = g40Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = g40Var.getChildAt(i);
                    if (!(childAt instanceof z40) || ((z40) childAt).getMessageObject() != hh7Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.p2.indexOf(hh7Var);
            if (this.n2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = pwa.K0;
                z2 = true;
                vh6 vh6Var = this.r1;
                if (z3) {
                    vh6Var.m0(indexOf);
                    return true;
                }
                vh6Var.m0(this.p2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = fqd.Gj;
            c8Var.setTextColor(fqd.u0(i, this.K0));
            c8Var.setIconColor(fqd.u0(i, this.K0));
        } else {
            int i2 = fqd.y8;
            c8Var.setTextColor(fqd.u0(i2, this.K0));
            c8Var.setIconColor(fqd.u0(i2, this.K0));
        }
    }

    @Override // d01
    public final int K() {
        b40 b40Var = this.w1;
        if (b40Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return b40Var.getMeasuredHeight() + this.u0;
        }
        int M = an.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = an.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + an.m);
    }

    public final void K0(final boolean z) {
        boolean E0 = E0();
        y71 y71Var = this.y1;
        y71 y71Var2 = this.x1;
        if (E0 || this.r2) {
            y71Var2.setVisibility(8);
            y71Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        y71Var2.setVisibility(0);
        y71Var.setVisibility(0);
        ViewPropertyAnimator duration = y71Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        c93 c93Var = c93.h;
        duration.setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: q30
            public final /* synthetic */ y40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                y40 y40Var = this.b;
                switch (b2) {
                    case 0:
                        y40Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        y40Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        y71Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: q30
            public final /* synthetic */ y40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                y40 y40Var = this.b;
                switch (b22) {
                    case 0:
                        y40Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        y40Var.y1.setVisibility(z2 ? 0 : 8);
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
    public final void L0(hh7 hh7Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(hh7Var.k.attachPath)) {
                file = new File(hh7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                gk4.I(this.a);
                file = gk4.P(hh7Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.y2);
                alertDialog$Builder.a.V = oo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                alertDialog$Builder.a.X = oo6.M0(2131746782, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(hh7Var.x1());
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
            this.y2.startActivityForResult(Intent.createChooser(intent, oo6.M0(2131745015, null)), 500);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void M0(boolean z, boolean z2) {
        byte b = 1;
        vg0 vg0Var = this.b2;
        b40 b40Var = this.a2;
        if (z) {
            if (b40Var.getVisibility() == 0 || this.e2) {
                return;
            }
            b40Var.setTag(1);
            o40 o40Var = this.A1;
            vg0Var.setImageBitmap(o40Var.a[o40Var.b ? 1 : 0].getImageReceiver().m());
            this.e2 = true;
            jba.d(new m30(this, b));
            b40Var.setVisibility(0);
            b40Var.animate().alpha(1.0f).setDuration(180L).setListener(new k40(this, (byte) 0)).start();
            vg0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (b40Var.getVisibility() != 0) {
            return;
        }
        b40Var.setTag(null);
        if (z2) {
            this.e2 = true;
            b40Var.animate().alpha(0.0f).setDuration(180L).setListener(new k40(this, b)).start();
            vg0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            b40Var.setAlpha(0.0f);
            b40Var.setVisibility(4);
            vg0Var.setImageBitmap(null);
            vg0Var.setScaleX(0.9f);
            vg0Var.setScaleY(0.9f);
        }
    }

    @Override // d01
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 0);
        int i = fqd.xj;
        n40 n40Var = this.l1;
        arrayList.add(new jrd(n40Var, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        int i2 = fqd.Bj;
        arrayList.add(new jrd(n40Var, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (ird) null, fqd.b5));
        arrayList.add(new jrd(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ej));
        int i3 = fqd.q7;
        t7 t7Var = this.N1;
        arrayList.add(new jrd(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.r7));
        int i4 = fqd.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new jrd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i4));
        arrayList.add(new jrd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, fqd.Gj));
        int i5 = fqd.y8;
        arrayList.add(new jrd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i5));
        int i6 = fqd.A8;
        arrayList.add(new jrd(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new jrd(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i4));
        arrayList.add(new jrd(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i5));
        arrayList.add(new jrd(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i6));
        d40 d40Var = this.C1;
        arrayList.add(new jrd(d40Var, new qi9[]{d40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new jrd(d40Var, new qi9[]{d40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new jrd(d40Var, new qi9[]{d40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = fqd.c6;
        arrayList.add(new jrd(d40Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i7));
        arrayList.add(new jrd(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i7));
        e40 e40Var = this.D1;
        arrayList.add(new jrd(e40Var, new qi9[]{e40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new jrd(e40Var, new qi9[]{e40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new jrd(e40Var, new qi9[]{e40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new jrd(e40Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i7));
        int i8 = fqd.R5;
        arrayList.add(new jrd(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i8));
        arrayList.add(new jrd(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i8));
        arrayList.add(new jrd(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        p40 p40Var = this.B1;
        arrayList.add(new jrd(p40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(p40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        p40 p40Var2 = this.E1;
        arrayList.add(new jrd(p40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(p40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.rj));
        return arrayList;
    }

    public final void N0(z40 z40Var, hh7 hh7Var) {
        byte b = 1;
        w66 J = w66.J(this.c, this.K0, z40Var, true);
        byte b2 = 3;
        if (E0()) {
            J.l(R.drawable.msg_forward, oo6.M0(2131750505, null), new u30(this, J, hh7Var, b2), !this.r2);
            J.l(R.drawable.msg_shareout, oo6.M0(2131745015, null), new u30(this, J, hh7Var, (byte) 4), !this.r2);
            J.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new u30(this, hh7Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, oo6.M0(2131753870, null), new s30(J, z0(J, hh7Var), b), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, oo6.M0(2131750505, null), new u30(this, J, hh7Var, (byte) 6), !this.r2);
            J.l(R.drawable.msg_share, oo6.M0(2131745015, null), new u30(this, J, hh7Var, (byte) 7), !this.r2);
            J.l(R.drawable.msg_view_file, oo6.M0(2131744898, null), new p30(this, hh7Var, b), hh7Var.i1() > 0);
        }
        J.Y(oo6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void O0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            an.r(o1Var);
            an.h3(o1Var);
        }
    }

    public final void P0() {
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.w1.getVisibility() == 0 ? an.M(150.0f) : -an.M(30.0f))) / 2);
    }

    @Override // d01
    public final boolean Q(float f, float f2) {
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
    public final void Q0() {
        Integer num;
        int h;
        float min;
        AnimatorSet animatorSet;
        boolean z;
        g40 g40Var = this.q1;
        if (g40Var.getChildCount() <= 0) {
            int paddingTop = g40Var.getPaddingTop();
            this.s2 = paddingTop;
            g40Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = g40Var.getChildAt(0);
        zm9 zm9Var = (zm9) g40Var.J(childAt);
        int top = childAt instanceof z40 ? childAt.getTop() : childAt.getBottom();
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || zm9Var == null || zm9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= an.M(12.0f);
        n40 n40Var = this.l1;
        Object tag = n40Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                n40Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(n40Var, (Property<n40, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n40Var, this.K2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.u2.setDuration(320L);
                this.u2.setInterpolator(c93.h);
                this.u2.addListener(new k40(this, b));
                this.u2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g40Var.getLayoutParams();
            h = wr1.h(11.0f, layoutParams.topMargin - an.m, top);
            if (this.s2 != h) {
                this.s2 = h;
                g40Var.setTopGlowOffset((h - layoutParams.topMargin) - an.m);
                this.b.invalidate();
            }
            int M2 = an.M(13.0f);
            min = this.u0 + ((int) (g40Var.getTranslationY() + ((this.s2 - this.u0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.u0) / (an.M(4.0f) + M2)) : 1.0f;
            this.F2 = min;
            if (min <= 0.5f && fr2.h(fqd.u0(fqd.b5, this.K0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.E2) {
                this.E2 = z2;
                an.q3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            n40Var.setTag(num);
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
            this.u2.setInterpolator(c93.h);
            this.u2.addListener(new k40(this, b2));
            this.u2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) g40Var.getLayoutParams();
        h = wr1.h(11.0f, layoutParams2.topMargin - an.m, top);
        if (this.s2 != h) {
        }
        int M22 = an.M(13.0f);
        if (this.u0 + ((int) (g40Var.getTranslationY() + ((this.s2 - this.u0) - M22))) < a.getCurrentActionBarHeight()) {
        }
        this.F2 = min;
        if (min <= 0.5f) {
            z2 = true;
        }
        if (z2 == this.E2) {
        }
    }

    public final void R0(boolean z) {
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
            if (z2 || !B0(f, S2[i])) {
                c8 c8Var = c8VarArr[i];
                int i2 = fqd.y8;
                c8Var.d(fqd.u0(i2, this.K0), fqd.u0(i2, this.K0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = fqd.zi;
                c8Var2.d(fqd.u0(i3, this.K0), fqd.u0(i3, this.K0));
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
    public final void S0(hh7 hh7Var, boolean z) {
        boolean z2;
        float f;
        int i;
        q40 q40Var = this.L1;
        if (q40Var != null) {
            if (q40Var.x) {
                i = (int) (hh7Var.P0() * q40Var.getProgress());
            } else {
                if (this.A2 >= 0.0f) {
                    int i2 = this.z2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        q40Var.e(z, hh7Var.b0);
                    } else {
                        q40Var.e(z, this.A2);
                    }
                    f = 1.0f;
                    if (!this.i2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                            if (MediaController.x().p0) {
                                f = gk4.I(this.a).v(this.t2, hh7Var.b0);
                            }
                            this.h2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        a8b a8bVar = this.g2;
                        a8bVar.m.i = f * 1000.0f;
                        a8bVar.h();
                    }
                    if (z2) {
                        i = hh7Var.i0;
                    } else {
                        i = (int) (hh7Var.P0() * q40Var.getProgress());
                        hh7Var.i0 = i;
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
                this.M1.l(an.h0(i, false, false), false);
            }
            q40Var.g(hh7Var);
        }
    }

    public final void T0() {
        int i = pwa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = fqd.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(fqd.u0(i2, this.K0));
                fqd.G1(t7Var.getBackground(), fqd.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(oo6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (pwa.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!pwa.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !pwa.J0 && !pwa.K0) {
            int i3 = fqd.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(fqd.u0(i3, this.K0));
            fqd.G1(t7Var.getBackground(), fqd.u0(fqd.c6, this.K0), true);
            t7Var.setContentDescription(oo6.M0(2131754781, null));
            return;
        }
        int i4 = fqd.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(fqd.u0(i4, this.K0));
        fqd.G1(t7Var.getBackground(), fqd.u0(i4, this.K0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(oo6.M0(2131754782, null));
        } else if (pwa.J0) {
            t7Var.setContentDescription(oo6.M0(2131744878, null));
        } else {
            t7Var.setContentDescription(oo6.M0(2131745588, null));
        }
    }

    public final void U0() {
        J0(this.W1, pwa.J0);
        J0(this.X1, pwa.K0);
        J0(this.V1, pwa.O0 == 1);
        J0(this.U1, pwa.O0 == 2);
    }

    public final void V0() {
        int u0 = fqd.u0(this.m2 ? fqd.U6 : fqd.b5, this.K0);
        if (u0 != this.M2) {
            this.M2 = u0;
            p0(u0);
        }
        int u02 = fqd.u0(fqd.Fj, this.K0);
        d40 d40Var = this.C1;
        if (d40Var != null) {
            d40Var.h(u02, "Triangle 3");
            d40Var.h(u02, "Triangle 4");
            d40Var.h(u02, "Rectangle 4");
        }
        e40 e40Var = this.D1;
        if (e40Var != null) {
            e40Var.h(u02, "Triangle 3");
            e40Var.h(u02, "Triangle 4");
            e40Var.h(u02, "Rectangle 4");
        }
        q40 q40Var = this.L1;
        if (q40Var != null) {
            q40Var.setOuterColor(fqd.u0(fqd.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            int u03 = fqd.u0(!B0(f, 1.0f) ? fqd.zi : fqd.r7, this.K0);
            d7b d7bVar = this.O1;
            if (d7bVar != null) {
                d7bVar.a.u(u03);
                Paint paint = d7bVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            fqd.G1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = fqd.u0(B0(f, S2[i]) ? fqd.zi : fqd.y8, this.K0);
                    c8VarArr[i].d(u04, u04);
                }
                i++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            f40 f40Var = this.I1;
            if (f40Var != null && f40Var.b()) {
                z = true;
            }
            int u05 = fqd.u0(fqd.y8, this.K0);
            int u06 = fqd.u0(fqd.z8, this.K0);
            int i2 = fqd.xi;
            c8Var.f(u05, u06, fqd.u0(i2, this.K0), z);
            this.H1.setSelectorColor((f40Var == null || !f40Var.b()) ? fqd.u0(fqd.c6, this.K0) : fqd.q1(0.1f, fqd.u0(i2, this.K0)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        if (r2.exists() == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(boolean z) {
        File file;
        vg0 vg0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        o40 o40Var;
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null) {
            if (!z) {
                this.q2 = null;
                return;
            }
        } else if (hh7Var.U3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = hh7Var == this.q2;
            this.q2 = hh7Var;
            long j = hh7Var.T;
            t7 t7Var = this.F1;
            if (j != 0 || hh7Var.i1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long E0 = hh7.E0(hh7Var.k);
            long j2 = hh7Var.I0() != null ? hh7Var.I0().id : 0L;
            boolean z3 = (E0 < 0 && wp7.w1(this.a).I2(E0)) || wp7.w1(this.a).I2(hh7.E0(hh7Var.k)) || hh7Var.k.noforwards;
            if (z3 != this.r2) {
                this.r2 = z3;
                b40 b40Var = this.w1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b40Var.getLayoutParams();
                layoutParams.height = an.M(((z3 || E0()) ? 0 : 52) + q28.I2);
                b40Var.setLayoutParams(layoutParams);
                View view = this.n1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = an.M(q28.I2 + ((E0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                t7Var.u(1);
                t7Var.u(2);
                t7Var.u(5);
                t7Var.u(6);
                t7Var.setAdditionalYOffset(-an.M(16.0f));
            } else {
                t7Var.S(1);
                t7Var.S(2);
                t7Var.S(5);
                t7Var.setAdditionalYOffset(-an.M(197.0f));
            }
            String str2 = hh7Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(hh7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                gk4.I(this.a);
                file = gk4.P(hh7Var.k, false, true);
            }
            Object[] objArr2 = pwa.v0 && ((int) hh7.E0(hh7Var.k)) != 0 && hh7Var.U3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Y1;
            q40 q40Var = this.L1;
            kh6 kh6Var = this.K1;
            if (exists || objArr2 == true) {
                bx3.q(this.a).v(this);
                kh6Var.setVisibility(4);
                q40Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String W0 = hh7Var.W0();
                bx3.q(this.a).a(W0, null, this);
                Float s = lz5.z().s(W0);
                kh6Var.a(false, s != null ? s.floatValue() : 0.0f);
                kh6Var.setVisibility(0);
                q40Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            S0(hh7Var, !z2);
            o40 o40Var2 = this.A1;
            vg0 vg0Var2 = !z2 ? o40Var2.a[!o40Var2.b ? 1 : 0] : o40Var2.a[o40Var2.b ? 1 : 0];
            w20 w20Var = MediaController.x().H0;
            if (!z2) {
                AnimatorSet animatorSet = o40Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                o40Var2.c = new AnimatorSet();
                boolean z4 = o40Var2.b;
                boolean z5 = !z4;
                o40Var2.b = z5;
                vg0[] vg0VarArr = o40Var2.a;
                vg0 vg0Var3 = vg0VarArr[z4 ? 1 : 0];
                vg0 vg0Var4 = vg0VarArr[z5 ? 1 : 0];
                boolean A = vg0Var3.getImageReceiver().A();
                vg0Var4.setAlpha(A ? 1.0f : 0.0f);
                vg0Var4.setScaleX(0.8f);
                vg0Var4.setScaleY(0.8f);
                vg0Var4.setVisibility(0);
                if (A) {
                    vg0Var3.bringToFront();
                } else {
                    vg0Var3.setVisibility(8);
                    vg0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(c93.g);
                ofFloat.addUpdateListener(new t40(objArr == true ? 1 : 0, vg0Var4, A));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vg0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(c93.i);
                    ofFloat2.addUpdateListener(new em(vg0Var3, vg0Var4, b));
                    ofFloat2.addListener(new g0(vg0Var3, (byte) 18));
                    o40Var = o40Var2;
                    o40Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    o40Var = o40Var2;
                    o40Var.c.play(ofFloat);
                }
                o40Var.c.start();
            }
            if (w20Var == null || (bitmap = w20Var.o) == null) {
                this.t2 = gk4.t(null, hh7Var.I0());
                this.i2 = false;
                String v0 = hh7Var.v0(false);
                mz5 D0 = D0(hh7Var);
                if (TextUtils.isEmpty(v0)) {
                    vg0Var = vg0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (D0 != null) {
                        vg0Var.h(1, 0L, null, D0, hh7Var, null, null, null);
                    } else {
                        str = null;
                        vg0Var.setImageDrawable(null);
                        vg0Var.invalidate();
                    }
                } else {
                    mz5 g = mz5.g(v0);
                    vg0Var = vg0Var2;
                    imageView = imageView2;
                    i = 8;
                    vg0Var.h(1, 0L, g, D0, hh7Var, null, null, null);
                }
                str = null;
                vg0Var.invalidate();
            } else {
                vg0Var2.setImageBitmap(bitmap);
                this.t2 = null;
                this.i2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.x().G();
            hv8 hv8Var = this.Z1;
            if (G) {
                hv8Var.a(false, true);
                imageView.setContentDescription(oo6.M0(2131754925, str));
            } else {
                hv8Var.a(true, true);
                imageView.setContentDescription(oo6.M0(2131754926, str));
            }
            String C1 = hh7Var.C1(true);
            String A1 = hh7Var.A1(true);
            this.B1.setText(C1);
            this.E1.setText(A1);
            qp7 K1 = wp7.w1(this.a).K1();
            this.x1.setLoading(K1.c);
            K0(K1.b.contains(Long.valueOf(j2)));
            int P0 = (int) hh7Var.P0();
            this.w2 = P0;
            TextView textView = this.S1;
            if (textView != null) {
                textView.setText(P0 != 0 ? an.h0(P0, false, false) : "-:--");
            }
            t7 t7Var2 = this.N1;
            if (P0 > 600) {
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
                arrayList2.add((hh7) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((hh7) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    hh7 hh7Var2 = (hh7) arrayList2.get(i5);
                    mz5 D02 = D0(hh7Var2);
                    if (D02 != null) {
                        if (D02.g != null) {
                            lz5 z6 = lz5.z();
                            z6.s.b(new py5(z6, D02.g, (byte) 4));
                        } else {
                            gk4.I(this.a).Y(D02, hh7Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // d01
    public final boolean d0(View view) {
        b40 b40Var = this.a2;
        if (view != b40Var) {
            return false;
        }
        b40Var.layout(0, 0, b40Var.getMeasuredWidth(), b40Var.getMeasuredHeight());
        return true;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z40 z40Var;
        hh7 messageObject;
        z40 z40Var2;
        hh7 messageObject2;
        hh7 hh7Var;
        int i3 = q28.j2;
        int i4 = q28.h2;
        int i5 = q28.i2;
        g40 g40Var = this.q1;
        if (i == i3 || i == i5 || i == i4) {
            W0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = g40Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = g40Var.getChildAt(i6);
                    if ((childAt instanceof z40) && (messageObject = (z40Var = (z40) childAt).getMessageObject()) != null && (hh7.d5(messageObject.k) || messageObject.U3())) {
                        z40Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.x().y0 != null) {
                    if (MediaController.x().G()) {
                        O0();
                    } else if (this.z2 == 1 && this.A2 != -1.0f) {
                        o1 o1Var = this.G2;
                        an.r(o1Var);
                        this.D2 = 0L;
                        o1Var.run();
                        this.A2 = -1.0f;
                    }
                }
            } else {
                if (((hh7) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = g40Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = g40Var.getChildAt(i7);
                    if ((childAt2 instanceof z40) && (messageObject2 = (z40Var2 = (z40) childAt2).getMessageObject()) != null && (hh7.d5(messageObject2.k) || messageObject2.U3())) {
                        z40Var2.b(false, true);
                    }
                }
            }
            kl2 kl2Var = this.G1;
            if (kl2Var != null) {
                kl2Var.a(fq.w());
                return;
            }
            return;
        }
        if (i == q28.g2) {
            hh7 hh7Var2 = MediaController.x().y0;
            if (hh7Var2 == null || !hh7Var2.U3()) {
                return;
            }
            S0(hh7Var2, false);
            return;
        }
        if (i == q28.S4) {
            R0(true);
            return;
        }
        int i8 = q28.M0;
        x40 x40Var = this.s1;
        if (i == i8) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            x40Var.f();
            return;
        }
        if (i == q28.N0) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            x40Var.f();
            if (pwa.K0) {
                g40Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                vh6 vh6Var = this.r1;
                vh6Var.K0();
                int M0 = vh6Var.M0();
                if (M0 != -1) {
                    View m = vh6Var.m(M0);
                    vh6Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.a2) {
            if (((String) objArr[0]).equals(this.t2)) {
                W0(false);
                this.i2 = true;
                return;
            }
            return;
        }
        if (i != q28.Z1) {
            if (i == q28.b4) {
                W0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.t2) || (hh7Var = MediaController.x().y0) == null) {
            return;
        }
        if (!this.i2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                r13 = MediaController.x().p0 ? gk4.I(this.a).v(this.t2, hh7Var.b0) : 1.0f;
                this.h2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            a8b a8bVar = this.g2;
            a8bVar.m.i = r13 * 1000.0f;
            a8bVar.h();
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.f(this.a).n(this, q28.h2);
        q28.f(this.a).n(this, q28.i2);
        q28.f(this.a).n(this, q28.j2);
        q28.f(this.a).n(this, q28.g2);
        q28.f(this.a).n(this, q28.a2);
        q28.f(this.a).n(this, q28.Z1);
        q28.f(this.a).n(this, q28.M0);
        q28.f(this.a).n(this, q28.N0);
        q28.f(this.a).n(this, q28.b4);
        q28.e().n(this, q28.S4);
        bx3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override // d01
    public final boolean f0(View view) {
        b40 b40Var = this.a2;
        if (view != b40Var) {
            return false;
        }
        uz0 uz0Var = this.c;
        b40Var.measure(View.MeasureSpec.makeMeasureSpec(uz0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(uz0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // zw3
    public final int getObserverTag() {
        return this.x2;
    }

    @Override // zw3
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && fr2.h(fqd.u0(fqd.b5, this.K0)) > 0.699999988079071d;
                if (z != this.E2) {
                    this.E2 = z;
                    an.q3(this, z);
                }
            }
        } catch (Exception e3) {
            lk4.g(e3, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        n40 n40Var = this.l1;
        if (n40Var != null && n40Var.r0) {
            n40Var.t(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.N1;
        if (t7Var != null) {
            int u0 = fqd.u0(!B0(MediaController.x().u0, 1.0f) ? fqd.zi : fqd.r7, this.K0);
            d7b d7bVar = this.O1;
            if (d7bVar != null) {
                d7bVar.a.u(u0);
                Paint paint = d7bVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(fqd.d0(u0 & 436207615, 1, an.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            f40 f40Var = this.I1;
            boolean z = f40Var != null && f40Var.b();
            int u02 = fqd.u0(fqd.y8, this.K0);
            int u03 = fqd.u0(fqd.z8, this.K0);
            int i = fqd.xi;
            c8Var.f(u02, u03, fqd.u0(i, this.K0), z);
            this.H1.setSelectorColor((f40Var == null || !f40Var.b()) ? fqd.u0(fqd.c6, this.K0) : fqd.q1(0.1f, fqd.u0(i, this.K0)));
        }
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.Aj));
        hashSet.add(Integer.valueOf(fqd.Ej));
        hashSet.add(Integer.valueOf(fqd.Dj));
        hashSet.add(Integer.valueOf(fqd.Td));
        hashSet.add(Integer.valueOf(fqd.Ud));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.gd));
        hashSet.add(Integer.valueOf(fqd.fd));
        hashSet.add(Integer.valueOf(fqd.Ue));
        hashSet.add(Integer.valueOf(fqd.yc));
        hashSet.add(Integer.valueOf(fqd.Te));
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final w66 z0(w66 w66Var, hh7 hh7Var) {
        qp7 K1 = wp7.w1(this.a).K1();
        TLRPC.Document I0 = hh7Var.I0();
        long j = I0 != null ? I0.id : 0L;
        w66 M = w66Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(w66Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, oo6.M0(2131753867, null), new u30(this, hh7Var, w66Var, b), !K1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, oo6.M0(2131753864, null), new u30(this, hh7Var, w66Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, oo6.M0(2131753868, null), new u30(this, hh7Var, w66Var, (byte) 2), false);
        M.k();
        M.p(12, an.M(200.0f), oo6.M0(2131753869, null));
        return M;
    }

    @Override // zw3
    public final void F(boolean z) {
    }

    @Override // zw3
    public final void S(String str) {
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
