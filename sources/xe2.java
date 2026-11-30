// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xe2 extends nx0 implements ap7 {
    public static final /* synthetic */ int f2 = 0;
    public final se2 A1;
    public final View B1;
    public final hn C1;
    public final hn D1;
    public final TextView E1;
    public we2 F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public jtb K1;
    public float L1;
    public ValueAnimator M1;
    public kh5 N1;
    public boolean O1;
    public nz3 P1;
    public e Q1;
    public s12 R1;
    public st S1;
    public hn T1;
    public boolean U1;
    public fn2 V1;
    public boolean W1;
    public boolean X1;
    public TL_stories.TL_premium_boostsStatus Y1;
    public float Z1;
    public ValueAnimator a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public int e2;
    public final ImageView l1;
    public final gd0 m1;
    public final TextView n1;
    public final TextView o1;
    public TLRPC.WallPaper p1;
    public final ve2 q1;
    public final av1 r1;
    public final nz3 s1;
    public final boolean t1;
    public final cv1 u1;
    public final l99 v1;
    public final a66 w1;
    public final pl4 x1;
    public final j49 y1;
    public final fi1 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe2(cv1 cv1Var, av1 av1Var) {
        super(1, (kqb) av1Var, (Context) cv1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.J1 = -1;
        this.W1 = false;
        this.X1 = false;
        this.Z1 = 0.0f;
        this.u1 = cv1Var;
        this.r1 = av1Var;
        this.s1 = av1Var.f;
        this.p1 = av1Var.g;
        this.t1 = pqb.I.o();
        ve2 ve2Var = new ve2(this.a, cv1Var.a(), av1Var, 0);
        this.q1 = ve2Var;
        this.p0 = false;
        this.c0 = false;
        this.w0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int i = pqb.i5;
            this.H0 = pqb.v0(i, this.J0);
            gl.p3(this, pqb.v0(i, this.J0), false, null);
            gl.j3(this, ((double) gl.B(this.H0)) > 0.721d);
        } else {
            L(pqb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.O = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(sc6.M0(2131745371, null));
        me4.w(textView, pqb.j5, this.J0, 1, 20.0f);
        textView.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.l1 = imageView;
        int M = gl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        gd0 gd0Var = new gd0(false);
        this.m1 = gd0Var;
        imageView.setImageDrawable(gd0Var);
        imageView.setOnClickListener(new ie2(this, b));
        frameLayout.addView(imageView, que.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, que.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = pqb.Fi;
        int v0 = pqb.v0(i2, this.J0);
        int M2 = gl.M(28.0f);
        j49 j49Var = new j49(R.raw.sun_outline, M2, M2, false, null);
        this.y1 = j49Var;
        this.G1 = !pqb.I.o();
        P0(pqb.I.o(), false);
        j49Var.E(true);
        j49Var.h = true;
        this.d2 = v0;
        j49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        fi1 fi1Var = new fi1((byte) 1, getContext(), this);
        this.z1 = fi1Var;
        fi1Var.setAnimation(j49Var);
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        fi1Var.setOnClickListener(new ie2(this, (byte) 2));
        frameLayout.addView(fi1Var, que.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.A1 = new se2(getContext());
        l99 l99Var = new l99(getContext(), null);
        this.v1 = l99Var;
        l99Var.setAdapter(ve2Var);
        l99Var.setDrawSelection(false);
        l99Var.setClipChildren(false);
        l99Var.setClipToPadding(false);
        l99Var.setHasFixedSize(true);
        l99Var.setItemAnimator(null);
        l99Var.setNestedScrollingEnabled(false);
        getContext();
        a66 a66Var = new a66(0, false);
        this.w1 = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        l99Var.setOnItemClickListener(new u(this, (byte) 12));
        l99Var.setOnScrollListener(new y(this, (byte) 26));
        pl4 pl4Var = new pl4(getContext(), this.J0);
        this.x1 = pl4Var;
        pl4Var.setViewType(14);
        pl4Var.setVisibility(0);
        frameLayout.addView(pl4Var, que.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(l99Var, que.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.B1 = view;
        int M3 = gl.M(6.0f);
        int v02 = pqb.v0(i2, this.J0);
        int i3 = pqb.Hi;
        int v03 = pqb.v0(i3, this.J0);
        Drawable i0 = pqb.i0(M3, M3, M3, M3, v02, v03, v03);
        jrb M4 = nrb.M(i2);
        jrb M5 = nrb.M(i3);
        kqb kqbVar = this.J0;
        view.setBackground(i0);
        nrb.j(view, i0, M4, M5, kqbVar);
        view.setOnClickListener(new ie2(this, (byte) 3));
        frameLayout.addView(view, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.E1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.p1 == null) {
            textView2.setText(sc6.M0(2131752095, null));
        } else {
            textView2.setText(sc6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar = new hn(getContext(), true, true, true);
        this.C1 = hnVar;
        hnVar.getDrawable().q(true);
        hnVar.n = false;
        hnVar.setGravity(17);
        int i4 = pqb.Ji;
        nrb.U(hnVar, i4, this.J0);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        frameLayout.addView(hnVar, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar2 = new hn(getContext(), true, true, true);
        this.D1 = hnVar2;
        hnVar2.getDrawable().q(true);
        hnVar2.n = false;
        hnVar2.setGravity(17);
        nrb.U(hnVar2, i4, this.J0);
        hnVar2.setTextSize(gl.M(12.0f));
        hnVar2.setAlpha(0.0f);
        hnVar2.setTranslationY(gl.M(11.0f));
        frameLayout.addView(hnVar2, que.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.p1 != null) {
            TextView textView3 = new TextView(getContext());
            this.n1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(sc6.M0(2131745804, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new ub1((Object) this, (Object) cv1Var, (byte) 20));
            frameLayout.addView(textView3, que.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.o1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (cv1Var.h() != null) {
                str = cec.k(cv1Var.h(), true);
            } else {
                TLRPC.Chat chat = cv1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(sc6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, que.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        U0();
        V0(false);
    }

    public static oqb E0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (pqb.O0(string) != null && !pqb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (pqb.O0(string2) != null && pqb.O0(string2).o()) {
            str2 = string2;
        }
        return z ? pqb.O0(str2) : pqb.O0(str);
    }

    public static void S0(jtb jtbVar) {
        if (jtbVar == null) {
            return;
        }
        float width = jtbVar.getWidth() / 2.0f;
        float width2 = jtbVar.getWidth();
        float height = jtbVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jtbVar, jtb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(nt3.e);
        ofFloat.addListener(new lb1((Object) jtbVar, (byte) 25));
        ofFloat.start();
    }

    @Override // nx0
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.i5));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(boolean z) {
        long j;
        TLRPC.ChatTheme chatTheme;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z2;
        char c;
        TLRPC.User h;
        boolean z3;
        if (this.W1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.Y1;
        byte b = 1;
        cv1 cv1Var = this.u1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < cv1Var.getMessagesController().l4.n2.f()) {
            cv1Var.getMessagesController().G0().b(cv1Var.a(), this.Y1, new he2(this, b));
            return;
        }
        nz3 nz3Var = this.F1.a;
        w21 w21Var = null;
        if (nz3Var != this.P1) {
            TLRPC.ChatTheme chatTheme2 = !nz3Var.a ? nz3Var.d : null;
            if (nz3Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) jf2.e(nz3Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) nz3Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = nz3Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                ij.k0(getContext(), this.J0, this.a, tL_starGiftUnique, j, new ge2(this, b));
                                return;
                            }
                            jf2.e(this.a).a(cv1Var.a(), false, false);
                            jf2.e(this.a).q(cv1Var.a(), srb.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = K0() ? null : this.r1.g;
                            boolean z4 = this.G1;
                            boolean z5 = this.t1;
                            jtb G0 = z4 != z5 ? G0() : null;
                            z2 = nz3Var.a;
                            av1 av1Var = this.r1;
                            if (z2) {
                                c = 0;
                                av1Var.q(null, wallPaper, G0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                av1Var.q(nz3Var, wallPaper, G0 == null, Boolean.valueOf(z5), false);
                            }
                            S0(G0);
                            this.H1 = true;
                            h = cv1Var.h();
                            if (h != null && !h.self) {
                                z3 = nz3Var.a;
                                b6b b6bVar = new b6b(getContext(), null, 1, -1, nz3Var.e(), cv1Var.getResourceProvider());
                                b6bVar.c.setVisibility(8);
                                String str = h.first_name;
                                TextView textView = b6bVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    ck9.r("ThemeAlsoAppliedForHint", null, 2131743834, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    ck9.r("ThemeAlsoDisabledForHint", null, 2131743833, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                w21Var = w21.g(cv1Var, b6bVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    jf2.e(this.a).a(cv1Var.a(), false, false);
                    jf2.e(this.a).q(cv1Var.a(), srb.c(chatTheme2), chatTheme2, true);
                    if (K0()) {
                    }
                    boolean z42 = this.G1;
                    boolean z52 = this.t1;
                    if (z42 != z52) {
                    }
                    z2 = nz3Var.a;
                    av1 av1Var2 = this.r1;
                    if (z2) {
                    }
                    S0(G0);
                    this.H1 = true;
                    h = cv1Var.h();
                    if (h != null) {
                        z3 = nz3Var.a;
                        b6b b6bVar2 = new b6b(getContext(), null, 1, -1, nz3Var.e(), cv1Var.getResourceProvider());
                        b6bVar2.c.setVisibility(8);
                        String str2 = h.first_name;
                        TextView textView2 = b6bVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        w21Var = w21.g(cv1Var, b6bVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = nz3Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            jf2.e(this.a).a(cv1Var.a(), false, false);
            jf2.e(this.a).q(cv1Var.a(), srb.c(chatTheme2), chatTheme2, true);
            if (K0()) {
            }
            boolean z422 = this.G1;
            boolean z522 = this.t1;
            if (z422 != z522) {
            }
            z2 = nz3Var.a;
            av1 av1Var22 = this.r1;
            if (z2) {
            }
            S0(G0);
            this.H1 = true;
            h = cv1Var.h();
            if (h != null) {
            }
        }
        dismiss();
        if (w21Var != null) {
            w21Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jtb G0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        cv1 cv1Var = this.u1;
        Activity parentActivity = cv1Var != null ? cv1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? gl.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = gl.I3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    yc4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
        if (bitmap2 != null) {
            return null;
        }
        jtb jtbVar = new jtb(parentActivity);
        jtbVar.setScaleType(ImageView.ScaleType.MATRIX);
        jtbVar.setImageBitmap(bitmap2);
        jtbVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        jtbVar.setRadius(0.0f);
        frameLayout.addView(jtbVar, new FrameLayout.LayoutParams(-1, -1));
        return jtbVar;
    }

    public final void H0() {
        if (!K0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = sc6.M0(2131752153, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752154, null);
        alertDialog$Builder.j(sc6.M0(2131752156, null), new ed(this) { // from class: je2
            public final /* synthetic */ xe2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar2, int i) {
                byte b2 = b;
                xe2 xe2Var = this.b;
                switch (b2) {
                    case 0:
                        xe2Var.F0(false);
                        break;
                    default:
                        xe2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(sc6.M0(2131752155, null), new ed(this) { // from class: je2
            public final /* synthetic */ xe2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar2, int i) {
                byte b22 = b2;
                xe2 xe2Var = this.b;
                switch (b22) {
                    case 0:
                        xe2Var.F0(false);
                        break;
                    default:
                        xe2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void I0() {
        try {
            int v0 = pqb.v0(pqb.Fi, this.J0);
            j49 j49Var = this.y1;
            if (j49Var != null && v0 != this.d2) {
                this.d2 = v0;
                j49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            gd0 gd0Var = this.m1;
            if (gd0Var != null) {
                int i = pqb.j5;
                gd0Var.a(pqb.v0(i, this.J0));
                gd0Var.b(pqb.v0(i, this.J0));
                ImageView imageView = this.l1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = pqb.v0(pqb.h5, this.J0);
            if (v02 != this.e2) {
                this.e2 = v02;
                s0(v02);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void J0() {
        if (this.J || this.H1) {
            return;
        }
        pqb.b = false;
        TLRPC.WallPaper wallPaper = K0() ? null : this.r1.g;
        nz3 nz3Var = this.F1.a;
        boolean z = nz3Var.a;
        boolean z2 = this.G1;
        av1 av1Var = this.r1;
        if (z) {
            av1Var.q(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            av1Var.q(nz3Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        s12 s12Var = this.R1;
        if (s12Var != null) {
            r22 r22Var = s12Var.l2;
            if (r22Var != null) {
                boolean z3 = this.G1;
                my0 my0Var = r22Var.w;
                ((ArrayList) my0Var.e).clear();
                WallpapersListActivity.z0((ArrayList) my0Var.e, z3);
                my0Var.f();
            }
            this.R1.I0();
        }
        ve2 ve2Var = this.q1;
        if (ve2Var == null || ve2Var.d == null) {
            return;
        }
        for (int i = 0; i < ve2Var.d.size(); i++) {
            ((we2) ve2Var.d.get(i)).c = this.G1 ? 1 : 0;
        }
        ve2Var.f();
    }

    public final boolean K0() {
        if (this.F1 == null) {
            return false;
        }
        nz3 nz3Var = this.P1;
        srb srbVar = nz3Var != null ? nz3Var.c : null;
        if (srbVar == null) {
            srbVar = srb.d("❌");
        }
        nz3 nz3Var2 = this.F1.a;
        srb srbVar2 = nz3Var2 != null ? nz3Var2.c : null;
        if (srbVar2 == null) {
            srbVar2 = srb.d("❌");
        }
        return !srb.a(srbVar, srbVar2);
    }

    public final void L0() {
        ArrayList arrayList;
        if (this.U1) {
            return;
        }
        jf2 e = jf2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.U1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new te2(this, e), false);
                return;
            }
            ue2 ue2Var = new ue2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            if2 if2Var = e.f;
            boolean z = currentTimeMillis - if2Var.b > 7200000;
            if (((ArrayList) if2Var.d) == null || !if2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                if2 if2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) if2Var2.e;
                tl_getUniqueGiftChatThemes.hash = if2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                dp3 dp3Var = jf2.s;
                Objects.requireNonNull(dp3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new ye2(dp3Var, b), new ze2(e, ue2Var, b));
            }
        }
    }

    public final void M0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        we2 we2Var = new we2((nz3) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.O1) {
            nz3 nz3Var = this.r1.f;
            this.P1 = nz3Var;
            if (nz3Var != null) {
                nz3Var.k();
            }
        }
        arrayList2.add(0, we2Var);
        if (!this.O1) {
            this.F1 = we2Var;
        }
        nz3 nz3Var2 = this.P1;
        srb srbVar = nz3Var2 != null ? nz3Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            nz3 nz3Var3 = (nz3) arrayList.get(i);
            we2 we2Var2 = new we2(nz3Var3);
            nz3Var3.m(this.a);
            we2Var2.c = this.G1 ? 1 : 0;
            if (srb.a(nz3Var3.c, srbVar)) {
                arrayList2.add(1, we2Var2);
                z = true;
            } else {
                arrayList2.add(we2Var2);
            }
            i++;
            z = z;
        }
        nz3 nz3Var4 = this.P1;
        if (nz3Var4 != null && !z) {
            we2 we2Var3 = new we2(nz3Var4);
            nz3Var4.m(this.a);
            we2Var3.c = this.G1 ? 1 : 0;
            arrayList2.add(1, we2Var3);
        }
        ve2 ve2Var = this.q1;
        ve2Var.d = arrayList2;
        ve2Var.f();
        this.z1.setVisibility(0);
        if (!this.O1) {
            O0(false);
            this.v1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.O1 = true;
        V0(true);
    }

    public final void N0() {
        if (this.J || this.H1) {
            return;
        }
        this.I1 = false;
        this.u1.getClass();
        TLRPC.WallPaper wallPaper = K0() ? null : this.p1;
        nz3 nz3Var = this.F1.a;
        boolean z = nz3Var.a;
        boolean z2 = this.G1;
        av1 av1Var = this.r1;
        if (z) {
            av1Var.q(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            av1Var.q(nz3Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void O0(boolean z) {
        ve2 ve2Var = this.q1;
        ArrayList arrayList = ve2Var.d;
        nz3 nz3Var = this.P1;
        a66 a66Var = this.w1;
        l99 l99Var = this.v1;
        if (nz3Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (srb.a(((we2) arrayList.get(i)).a.c, this.P1.c)) {
                        this.F1 = (we2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.J1 = i;
                ve2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, ve2Var.d.size() - 1);
                if (z) {
                    l99Var.B0(min);
                } else {
                    a66Var.g1(min, 0);
                }
            }
        } else {
            this.F1 = (we2) arrayList.get(0);
            ve2Var.E(0);
            if (z) {
                l99Var.B0(0);
            } else {
                a66Var.g1(0, 0);
            }
        }
        N0();
    }

    public final void P0(boolean z, boolean z2) {
        if (this.G1 != z) {
            this.G1 = z;
            fi1 fi1Var = this.z1;
            j49 j49Var = this.y1;
            if (z2) {
                j49Var.K(z ? j49Var.e[0] : 0);
                if (fi1Var != null) {
                    fi1Var.d();
                    return;
                }
                return;
            }
            int i = z ? j49Var.e[0] - 1 : 0;
            j49Var.I(i, false, true);
            j49Var.K(i);
            if (fi1Var != null) {
                fi1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        Bitmap bitmap;
        if (this.J || this.b2) {
            return;
        }
        ValueAnimator valueAnimator = this.M1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        cv1 cv1Var = this.u1;
        FrameLayout frameLayout = (FrameLayout) cv1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = cv1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = gl.B0(window);
            Bitmap B02 = B0 != null ? gl.B0(window2) : null;
            if (B0 != null) {
                if (B02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(B0, r6[0] - r7[0], r6[1] - r7[1], (Paint) null);
                    canvas.drawBitmap(B02, 0.0f, 0.0f, (Paint) null);
                    B0.recycle();
                    B02.recycle();
                    fi1 fi1Var = this.z1;
                    if (bitmap == null) {
                        jtb.a(bitmap, null, fi1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        fi1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        fi1Var.setAlpha(1.0f);
                    }
                    fi1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (fi1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (fi1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    sx1 sx1Var = jtb.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    jtb jtbVar = new jtb(getContext());
                    jtbVar.setScaleType(ImageView.ScaleType.MATRIX);
                    jtbVar.setImageBitmap(bitmap);
                    jtbVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.y1.getColorFilter();
                    jtbVar.n = fi1Var;
                    jtbVar.r = colorFilter;
                    jtbVar.setRadius(!z ? 0.0f : sqrt);
                    this.K1 = jtbVar;
                    jtbVar.setOnTouchListener(new e02((byte) 4));
                    this.L1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M1 = ofFloat;
                    ofFloat.addUpdateListener(new le2(this, jtbVar, sqrt, z));
                    this.M1.addListener(new lb1((Object) this, (byte) 24));
                    this.M1.setDuration(400L);
                    this.M1.setInterpolator(nt3.e);
                    this.M1.start();
                    frameLayout2.addView(this.K1, new ViewGroup.LayoutParams(-1, -1));
                    gl.d3(new odc((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        bitmap = null;
        fi1 fi1Var2 = this.z1;
        if (bitmap == null) {
        }
        fi1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (fi1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (fi1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        sx1 sx1Var2 = jtb.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        jtb jtbVar2 = new jtb(getContext());
        jtbVar2.setScaleType(ImageView.ScaleType.MATRIX);
        jtbVar2.setImageBitmap(bitmap);
        jtbVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.y1.getColorFilter();
        jtbVar2.n = fi1Var2;
        jtbVar2.r = colorFilter2;
        jtbVar2.setRadius(!z ? 0.0f : sqrt2);
        this.K1 = jtbVar2;
        jtbVar2.setOnTouchListener(new e02((byte) 4));
        this.L1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.M1 = ofFloat2;
        ofFloat2.addUpdateListener(new le2(this, jtbVar2, sqrt2, z));
        this.M1.addListener(new lb1((Object) this, (byte) 24));
        this.M1.setDuration(400L);
        this.M1.setInterpolator(nt3.e);
        this.M1.start();
        frameLayout2.addView(this.K1, new ViewGroup.LayoutParams(-1, -1));
        gl.d3(new odc((byte) 12, this, z));
    }

    public final void R0(ftb ftbVar) {
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        cv1 cv1Var = this.u1;
        ftbVar.a.a = cv1Var.getResourceProvider();
        ftbVar.r1 = new re2(this);
        bg0Var.c = new jc((byte) 24);
        bg0Var.d = new ge2(this, (byte) 5);
        bg0Var.b = new ge2(this, (byte) 6);
        bg0Var.e = true;
        this.Q1 = ftbVar;
        cv1Var.showAsSheet(ftbVar, bg0Var);
    }

    @Override // nx0
    public final ArrayList S() {
        ke2 ke2Var = new ke2(this);
        ArrayList arrayList = new ArrayList();
        if (this.u1.w7) {
            e eVar = this.Q1;
            if (eVar instanceof ftb) {
                arrayList.addAll(((ftb) eVar).T0());
                return arrayList;
            }
        }
        s12 s12Var = this.R1;
        if (s12Var != null) {
            arrayList.addAll(s12Var.S());
        }
        int i = 0;
        arrayList.add(new prb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, ke2Var, pqb.h5));
        int i2 = pqb.Fi;
        View view = this.B1;
        arrayList.add(new prb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((prb) obj).n = this.r1;
        }
        return arrayList;
    }

    public final void T0(oqb oqbVar) {
        if (oqbVar == null || oqbVar == pqb.I) {
            return;
        }
        this.b2 = true;
        try {
            ep7.e().k(ep7.w4, oqbVar, Boolean.FALSE, null, -1);
        } finally {
            this.b2 = false;
        }
    }

    public final void U0() {
        TextView textView = this.o1;
        if (textView != null) {
            nrb.X(textView, pqb.p5, this.J0);
            int M = gl.M(6.0f);
            int i = pqb.Fi;
            int o = en2.o(pqb.v0(i, this.J0), 76);
            hf0 i0 = pqb.i0(M, M, M, M, 0, o, o);
            jrb g = nrb.g(i, 76);
            kqb kqbVar = this.J0;
            textView.setBackground(i0);
            nrb.j(textView, i0, null, g, kqbVar);
        }
        TextView textView2 = this.n1;
        if (textView2 != null) {
            int i2 = pqb.p7;
            nrb.X(textView2, i2, this.J0);
            int M2 = gl.M(6.0f);
            int o2 = en2.o(pqb.v0(i2, this.J0), 76);
            hf0 i02 = pqb.i0(M2, M2, M2, M2, 0, o2, o2);
            jrb g2 = nrb.g(i2, 76);
            kqb kqbVar2 = this.J0;
            textView2.setBackground(i02);
            nrb.j(textView2, i02, null, g2, kqbVar2);
        }
        int i3 = pqb.j5;
        hf0 f0 = pqb.f0(en2.o(pqb.v0(i3, this.J0), 30), 1, -1);
        jrb g3 = nrb.g(i3, 30);
        kqb kqbVar3 = this.J0;
        ImageView imageView = this.l1;
        nrb.R(imageView, f0, null, g3, kqbVar3);
        int v0 = pqb.v0(i3, this.J0);
        gd0 gd0Var = this.m1;
        gd0Var.a(v0);
        gd0Var.b(pqb.v0(i3, this.J0));
        imageView.invalidate();
        int i4 = pqb.Fi;
        nrb.R(this.z1, pqb.f0(en2.o(pqb.v0(i4, this.J0), 30), 1, -1), null, nrb.g(i4, 30), this.J0);
        int i5 = pqb.m5;
        kqb kqbVar4 = this.J0;
        TextView textView3 = this.E1;
        nrb.X(textView3, i5, kqbVar4);
        int M3 = gl.M(6.0f);
        int o3 = en2.o(pqb.v0(i4, this.J0), 76);
        nrb.R(textView3, pqb.i0(M3, M3, M3, M3, 0, o3, o3), null, nrb.g(i4, 76), this.J0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, hn] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(boolean z) {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        nz3 nz3Var;
        cv1 cv1Var = this.u1;
        TLRPC.Chat chat = cv1Var.e;
        byte b = 0;
        if (chat != null && !this.W1 && !this.X1 && this.Y1 == null) {
            this.W1 = true;
            cv1Var.getMessagesController().G0().a(cv1Var.a(), new he2(this, b));
        }
        boolean z4 = this.O1;
        pl4 pl4Var = this.x1;
        gd0 gd0Var = this.m1;
        TextView textView = this.o1;
        ?? r10 = this.D1;
        TextView textView2 = this.n1;
        TextView textView3 = this.E1;
        View view = this.B1;
        hn hnVar = this.C1;
        if (!z4) {
            gd0Var.c(z, 1.0f);
            view.setEnabled(false);
            gl.U3(textView3, false, 0.9f, false, z);
            gl.U3(textView2, false, 0.9f, false, z);
            gl.U3(view, false, 1.0f, false, z);
            gl.U3(hnVar, false, 0.9f, false, z);
            gl.U3(r10, false, 0.9f, false, z);
            gl.U3(textView, false, 0.9f, false, z);
            gl.U3(pl4Var, true, 1.0f, true, z);
            return;
        }
        gl.U3(pl4Var, false, 1.0f, true, z);
        if (!K0()) {
            gd0Var.c(z, 1.0f);
            view.setEnabled(false);
            gl.U3(textView3, true, 0.9f, false, z);
            gl.U3(textView2, true, 0.9f, false, z);
            gl.U3(view, false, 1.0f, false, z);
            gl.U3(hnVar, false, 0.9f, false, z);
            gl.U3(r10, false, 0.9f, false, z);
            gl.U3(textView, false, 0.9f, false, z);
            return;
        }
        gd0Var.c(z, 0.0f);
        view.setEnabled(true);
        we2 we2Var = this.F1;
        if (we2Var == null || (nz3Var = we2Var.a) == null || !nz3Var.a) {
            hnVar.setText(sc6.M0(2131752204, null));
            if (chat != null && (tL_premium_boostsStatus = this.Y1) != null && tL_premium_boostsStatus.level < cv1Var.getMessagesController().l4.n2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                fn2 fn2Var = this.V1;
                if (fn2Var == null) {
                    fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                    this.V1 = fn2Var;
                    fn2Var.n = 1;
                }
                spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.G(cv1Var.getMessagesController().l4.n2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || hnVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.a2;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.a2 = null;
                }
                if (z3) {
                    this.Z1 = z2 ? 1.0f : 0.0f;
                    hnVar.setTranslationY((-gl.M(7.0f)) * this.Z1);
                } else {
                    float f = this.Z1;
                    float f3 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.a2 = ofFloat;
                    ofFloat.addUpdateListener(new dz1(this, (byte) 10));
                    this.a2.addListener(new y7((byte) 20, (Object) this, z2));
                    this.a2.start();
                }
                gl.U3(textView3, false, 0.9f, false, z);
                gl.U3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                gl.U3(view, z5, 1.0f, false, z);
                gl.U3(hnVar, z5, 0.9f, false, z);
                gl.T3(r10, z2, 0.9f, false, 0.7f, z, null);
                gl.U3(textView, z5, 0.9f, false, z);
            }
        } else {
            hnVar.setText(sc6.M0(2131752171, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.a2;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        gl.U3(textView3, false, 0.9f, false, z);
        gl.U3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        gl.U3(view, z52, 1.0f, false, z);
        gl.U3(hnVar, z52, 0.9f, false, z);
        gl.T3(r10, z2, 0.9f, false, 0.7f, z, null);
        gl.U3(textView, z52, 0.9f, false, z);
    }

    @Override // nx0
    public final boolean c0(MotionEvent motionEvent) {
        if (motionEvent == null || !K0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.u1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // nx0
    public final void d0(float f) {
        kh5 kh5Var = this.N1;
        if (kh5Var != null) {
            kh5Var.a();
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            ep7.f(this.a).d(new ge2(this, (byte) 0));
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        ep7.e().n(this, ep7.l4);
        super.dismiss();
        this.u1.getClass();
        boolean z = this.H1;
        boolean z2 = this.t1;
        jtb G0 = (z || this.G1 == z2) ? null : G0();
        if (!this.H1) {
            av1 av1Var = this.r1;
            TLRPC.WallPaper wallPaper = av1Var.g;
            if (wallPaper == null) {
                wallPaper = this.p1;
            }
            av1Var.q(this.s1, wallPaper, G0 == null, Boolean.valueOf(z2), false);
        }
        if (this.G1 != z2) {
            oqb E0 = pqb.I.o() == z2 ? pqb.I : E0(z2);
            if (this.c2) {
                T0(E0);
            } else {
                pqb.t(E0, false, z2);
            }
        }
        this.c2 = false;
        S0(G0);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        H0();
    }

    @Override // nx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        jf2 e = jf2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ep7.e().b(this, ep7.l4);
        this.H1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            L0();
        } else {
            M0(e.d(7));
        }
        if (this.u1.h() == null || kha.a1 <= 0 || this.u1.h().self) {
            return;
        }
        kha.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", kha.a1).apply();
        kh5 kh5Var = new kh5(9, this.u1.getResourceProvider(), getContext(), false);
        this.N1 = kh5Var;
        kh5Var.setVisibility(4);
        this.N1.setShowingDuration(5000L);
        this.N1.setBottomOffset(-gl.M(8.0f));
        boolean z = this.G1;
        kh5 kh5Var2 = this.N1;
        if (z) {
            kh5Var2.setText(gl.T2(sc6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
        } else {
            kh5Var2.setText(gl.T2(sc6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
        }
        gl.e3(new ge2(this, b), 1500L);
        this.c.addView(this.N1, que.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // nx0
    public final void p0() {
        int v0;
        super.p0();
        I0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.G0 != -1 || this.H0 == (v0 = pqb.v0(pqb.i5, this.J0))) {
                return;
            }
            this.H0 = v0;
            gl.p3(this, v0, false, null);
            gl.j3(this, ((double) gl.B(v0)) > 0.721d);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
