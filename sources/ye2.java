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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ye2 extends nx0 implements hq7 {
    public static final /* synthetic */ int f2 = 0;
    public final te2 A1;
    public final View B1;
    public final in C1;
    public final in D1;
    public final TextView E1;
    public xe2 F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public rub K1;
    public float L1;
    public ValueAnimator M1;
    public oi5 N1;
    public boolean O1;
    public qz3 P1;
    public e Q1;
    public s12 R1;
    public st S1;
    public in T1;
    public boolean U1;
    public gn2 V1;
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
    public final we2 q1;
    public final av1 r1;
    public final qz3 s1;
    public final boolean t1;
    public final cv1 u1;
    public final ra9 v1;
    public final e76 w1;
    public final ul4 x1;
    public final p59 y1;
    public final fi1 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye2(cv1 cv1Var, av1 av1Var) {
        super(1, (trb) av1Var, (Context) cv1Var.getParentActivity(), true);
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
        this.t1 = xrb.I.o();
        we2 we2Var = new we2(this.a, cv1Var.a(), av1Var, 0);
        this.q1 = we2Var;
        this.p0 = false;
        this.c0 = false;
        this.w0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int i = xrb.i5;
            this.H0 = xrb.v0(i, this.J0);
            hl.p3(this, xrb.v0(i, this.J0), false, null);
            hl.j3(this, ((double) hl.B(this.H0)) > 0.721d);
        } else {
            L(xrb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.O = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(xd6.M0(2131745371, null));
        se4.x(textView, xrb.j5, this.J0, 1, 20.0f);
        textView.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.l1 = imageView;
        int M = hl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        gd0 gd0Var = new gd0(false);
        this.m1 = gd0Var;
        imageView.setImageDrawable(gd0Var);
        imageView.setOnClickListener(new je2(this, b));
        frameLayout.addView(imageView, rwe.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = xrb.Fi;
        int v0 = xrb.v0(i2, this.J0);
        int M2 = hl.M(28.0f);
        p59 p59Var = new p59(R.raw.sun_outline, M2, M2, false, null);
        this.y1 = p59Var;
        this.G1 = !xrb.I.o();
        P0(xrb.I.o(), false);
        p59Var.E(true);
        p59Var.h = true;
        this.d2 = v0;
        p59Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        fi1 fi1Var = new fi1((byte) 1, getContext(), this);
        this.z1 = fi1Var;
        fi1Var.setAnimation(p59Var);
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        fi1Var.setOnClickListener(new je2(this, (byte) 2));
        frameLayout.addView(fi1Var, rwe.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.A1 = new te2(getContext());
        ra9 ra9Var = new ra9(getContext(), null);
        this.v1 = ra9Var;
        ra9Var.setAdapter(we2Var);
        ra9Var.setDrawSelection(false);
        ra9Var.setClipChildren(false);
        ra9Var.setClipToPadding(false);
        ra9Var.setHasFixedSize(true);
        ra9Var.setItemAnimator(null);
        ra9Var.setNestedScrollingEnabled(false);
        getContext();
        e76 e76Var = new e76(0, false);
        this.w1 = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        ra9Var.setOnItemClickListener(new u(this, (byte) 12));
        ra9Var.setOnScrollListener(new y(this, (byte) 26));
        ul4 ul4Var = new ul4(getContext(), this.J0);
        this.x1 = ul4Var;
        ul4Var.setViewType(14);
        ul4Var.setVisibility(0);
        frameLayout.addView(ul4Var, rwe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ra9Var, rwe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.B1 = view;
        int M3 = hl.M(6.0f);
        int v02 = xrb.v0(i2, this.J0);
        int i3 = xrb.Hi;
        int v03 = xrb.v0(i3, this.J0);
        Drawable i0 = xrb.i0(M3, M3, M3, M3, v02, v03, v03);
        rsb M4 = vsb.M(i2);
        rsb M5 = vsb.M(i3);
        trb trbVar = this.J0;
        view.setBackground(i0);
        vsb.j(view, i0, M4, M5, trbVar);
        view.setOnClickListener(new je2(this, (byte) 3));
        frameLayout.addView(view, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.E1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.p1 == null) {
            textView2.setText(xd6.M0(2131752095, null));
        } else {
            textView2.setText(xd6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        in inVar = new in(getContext(), true, true, true);
        this.C1 = inVar;
        inVar.getDrawable().q(true);
        inVar.n = false;
        inVar.setGravity(17);
        int i4 = xrb.Ji;
        vsb.U(inVar, i4, this.J0);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTypeface(hl.o());
        frameLayout.addView(inVar, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        in inVar2 = new in(getContext(), true, true, true);
        this.D1 = inVar2;
        inVar2.getDrawable().q(true);
        inVar2.n = false;
        inVar2.setGravity(17);
        vsb.U(inVar2, i4, this.J0);
        inVar2.setTextSize(hl.M(12.0f));
        inVar2.setAlpha(0.0f);
        inVar2.setTranslationY(hl.M(11.0f));
        frameLayout.addView(inVar2, rwe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.p1 != null) {
            TextView textView3 = new TextView(getContext());
            this.n1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(xd6.M0(2131745804, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new ub1((Object) this, (Object) cv1Var, (byte) 20));
            frameLayout.addView(textView3, rwe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.o1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (cv1Var.i() != null) {
                str = jfc.k(cv1Var.i(), true);
            } else {
                TLRPC.Chat chat = cv1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(xd6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, rwe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        U0();
        V0(false);
    }

    public static wrb E0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (xrb.O0(string) != null && !xrb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (xrb.O0(string2) != null && xrb.O0(string2).o()) {
            str2 = string2;
        }
        return z ? xrb.O0(str2) : xrb.O0(str);
    }

    public static void S0(rub rubVar) {
        if (rubVar == null) {
            return;
        }
        float width = rubVar.getWidth() / 2.0f;
        float width2 = rubVar.getWidth();
        float height = rubVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rubVar, rub.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(rt3.e);
        ofFloat.addListener(new lb1((Object) rubVar, (byte) 25));
        ofFloat.start();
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
        TLRPC.User i;
        boolean z3;
        if (this.W1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.Y1;
        byte b = 1;
        cv1 cv1Var = this.u1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < cv1Var.getMessagesController().l4.o2.f()) {
            cv1Var.getMessagesController().G0().b(cv1Var.a(), this.Y1, new ie2(this, b));
            return;
        }
        qz3 qz3Var = this.F1.a;
        w21 w21Var = null;
        if (qz3Var != this.P1) {
            TLRPC.ChatTheme chatTheme2 = !qz3Var.a ? qz3Var.d : null;
            if (qz3Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) kf2.e(qz3Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) qz3Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = qz3Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                jj.k0(getContext(), this.J0, this.a, tL_starGiftUnique, j, new he2(this, b));
                                return;
                            }
                            kf2.e(this.a).a(cv1Var.a(), false, false);
                            kf2.e(this.a).q(cv1Var.a(), atb.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = K0() ? null : this.r1.g;
                            boolean z4 = this.G1;
                            boolean z5 = this.t1;
                            rub G0 = z4 != z5 ? G0() : null;
                            z2 = qz3Var.a;
                            av1 av1Var = this.r1;
                            if (z2) {
                                c = 0;
                                av1Var.q(null, wallPaper, G0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                av1Var.q(qz3Var, wallPaper, G0 == null, Boolean.valueOf(z5), false);
                            }
                            S0(G0);
                            this.H1 = true;
                            i = cv1Var.i();
                            if (i != null && !i.self) {
                                z3 = qz3Var.a;
                                h7b h7bVar = new h7b(getContext(), null, 1, -1, qz3Var.e(), cv1Var.getResourceProvider());
                                h7bVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = h7bVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    jl9.q("ThemeAlsoAppliedForHint", null, 2131743834, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    jl9.q("ThemeAlsoDisabledForHint", null, 2131743833, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                w21Var = w21.g(cv1Var, h7bVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    kf2.e(this.a).a(cv1Var.a(), false, false);
                    kf2.e(this.a).q(cv1Var.a(), atb.c(chatTheme2), chatTheme2, true);
                    if (K0()) {
                    }
                    boolean z42 = this.G1;
                    boolean z52 = this.t1;
                    if (z42 != z52) {
                    }
                    z2 = qz3Var.a;
                    av1 av1Var2 = this.r1;
                    if (z2) {
                    }
                    S0(G0);
                    this.H1 = true;
                    i = cv1Var.i();
                    if (i != null) {
                        z3 = qz3Var.a;
                        h7b h7bVar2 = new h7b(getContext(), null, 1, -1, qz3Var.e(), cv1Var.getResourceProvider());
                        h7bVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = h7bVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        w21Var = w21.g(cv1Var, h7bVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = qz3Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            kf2.e(this.a).a(cv1Var.a(), false, false);
            kf2.e(this.a).q(cv1Var.a(), atb.c(chatTheme2), chatTheme2, true);
            if (K0()) {
            }
            boolean z422 = this.G1;
            boolean z522 = this.t1;
            if (z422 != z522) {
            }
            z2 = qz3Var.a;
            av1 av1Var22 = this.r1;
            if (z2) {
            }
            S0(G0);
            this.H1 = true;
            i = cv1Var.i();
            if (i != null) {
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
    public final rub G0() {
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
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? hl.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = hl.I3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    ed4.g(th, true);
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
        rub rubVar = new rub(parentActivity);
        rubVar.setScaleType(ImageView.ScaleType.MATRIX);
        rubVar.setImageBitmap(bitmap2);
        rubVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        rubVar.setRadius(0.0f);
        frameLayout.addView(rubVar, new FrameLayout.LayoutParams(-1, -1));
        return rubVar;
    }

    public final void H0() {
        if (!K0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = xd6.M0(2131752153, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752154, null);
        alertDialog$Builder.j(xd6.M0(2131752156, null), new fd(this) { // from class: ke2
            public final /* synthetic */ ye2 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i) {
                byte b2 = b;
                ye2 ye2Var = this.b;
                switch (b2) {
                    case 0:
                        ye2Var.F0(false);
                        break;
                    default:
                        ye2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(xd6.M0(2131752155, null), new fd(this) { // from class: ke2
            public final /* synthetic */ ye2 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i) {
                byte b22 = b2;
                ye2 ye2Var = this.b;
                switch (b22) {
                    case 0:
                        ye2Var.F0(false);
                        break;
                    default:
                        ye2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void I0() {
        try {
            int v0 = xrb.v0(xrb.Fi, this.J0);
            p59 p59Var = this.y1;
            if (p59Var != null && v0 != this.d2) {
                this.d2 = v0;
                p59Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            gd0 gd0Var = this.m1;
            if (gd0Var != null) {
                int i = xrb.j5;
                gd0Var.a(xrb.v0(i, this.J0));
                gd0Var.b(xrb.v0(i, this.J0));
                ImageView imageView = this.l1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = xrb.v0(xrb.h5, this.J0);
            if (v02 != this.e2) {
                this.e2 = v02;
                t0(v02);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void J0() {
        if (this.J || this.H1) {
            return;
        }
        xrb.b = false;
        TLRPC.WallPaper wallPaper = K0() ? null : this.r1.g;
        qz3 qz3Var = this.F1.a;
        boolean z = qz3Var.a;
        boolean z2 = this.G1;
        av1 av1Var = this.r1;
        if (z) {
            av1Var.q(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            av1Var.q(qz3Var, wallPaper, false, Boolean.valueOf(z2), true);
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
        we2 we2Var = this.q1;
        if (we2Var == null || we2Var.d == null) {
            return;
        }
        for (int i = 0; i < we2Var.d.size(); i++) {
            ((xe2) we2Var.d.get(i)).c = this.G1 ? 1 : 0;
        }
        we2Var.f();
    }

    public final boolean K0() {
        if (this.F1 == null) {
            return false;
        }
        qz3 qz3Var = this.P1;
        atb atbVar = qz3Var != null ? qz3Var.c : null;
        if (atbVar == null) {
            atbVar = atb.d("❌");
        }
        qz3 qz3Var2 = this.F1.a;
        atb atbVar2 = qz3Var2 != null ? qz3Var2.c : null;
        if (atbVar2 == null) {
            atbVar2 = atb.d("❌");
        }
        return !atb.a(atbVar, atbVar2);
    }

    public final void L0() {
        ArrayList arrayList;
        if (this.U1) {
            return;
        }
        kf2 e = kf2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.U1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new ue2(this, e), false);
                return;
            }
            ve2 ve2Var = new ve2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            jf2 jf2Var = e.f;
            boolean z = currentTimeMillis - jf2Var.b > 7200000;
            if (((ArrayList) jf2Var.d) == null || !jf2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                jf2 jf2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) jf2Var2.e;
                tl_getUniqueGiftChatThemes.hash = jf2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                gp3 gp3Var = kf2.s;
                Objects.requireNonNull(gp3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new ze2(gp3Var, b), new af2(e, ve2Var, b));
            }
        }
    }

    public final void M0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        xe2 xe2Var = new xe2((qz3) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.O1) {
            qz3 qz3Var = this.r1.f;
            this.P1 = qz3Var;
            if (qz3Var != null) {
                qz3Var.k();
            }
        }
        arrayList2.add(0, xe2Var);
        if (!this.O1) {
            this.F1 = xe2Var;
        }
        qz3 qz3Var2 = this.P1;
        atb atbVar = qz3Var2 != null ? qz3Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            qz3 qz3Var3 = (qz3) arrayList.get(i);
            xe2 xe2Var2 = new xe2(qz3Var3);
            qz3Var3.m(this.a);
            xe2Var2.c = this.G1 ? 1 : 0;
            if (atb.a(qz3Var3.c, atbVar)) {
                arrayList2.add(1, xe2Var2);
                z = true;
            } else {
                arrayList2.add(xe2Var2);
            }
            i++;
            z = z;
        }
        qz3 qz3Var4 = this.P1;
        if (qz3Var4 != null && !z) {
            xe2 xe2Var3 = new xe2(qz3Var4);
            qz3Var4.m(this.a);
            xe2Var3.c = this.G1 ? 1 : 0;
            arrayList2.add(1, xe2Var3);
        }
        we2 we2Var = this.q1;
        we2Var.d = arrayList2;
        we2Var.f();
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
        qz3 qz3Var = this.F1.a;
        boolean z = qz3Var.a;
        boolean z2 = this.G1;
        av1 av1Var = this.r1;
        if (z) {
            av1Var.q(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            av1Var.q(qz3Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void O0(boolean z) {
        we2 we2Var = this.q1;
        ArrayList arrayList = we2Var.d;
        qz3 qz3Var = this.P1;
        e76 e76Var = this.w1;
        ra9 ra9Var = this.v1;
        if (qz3Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (atb.a(((xe2) arrayList.get(i)).a.c, this.P1.c)) {
                        this.F1 = (xe2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.J1 = i;
                we2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, we2Var.d.size() - 1);
                if (z) {
                    ra9Var.B0(min);
                } else {
                    e76Var.g1(min, 0);
                }
            }
        } else {
            this.F1 = (xe2) arrayList.get(0);
            we2Var.E(0);
            if (z) {
                ra9Var.B0(0);
            } else {
                e76Var.g1(0, 0);
            }
        }
        N0();
    }

    public final void P0(boolean z, boolean z2) {
        if (this.G1 != z) {
            this.G1 = z;
            fi1 fi1Var = this.z1;
            p59 p59Var = this.y1;
            if (z2) {
                p59Var.K(z ? p59Var.e[0] : 0);
                if (fi1Var != null) {
                    fi1Var.d();
                    return;
                }
                return;
            }
            int i = z ? p59Var.e[0] - 1 : 0;
            p59Var.I(i, false, true);
            p59Var.K(i);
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
            Bitmap B0 = hl.B0(window);
            Bitmap B02 = B0 != null ? hl.B0(window2) : null;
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
                        rub.a(bitmap, null, fi1Var);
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
                    sx1 sx1Var = rub.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    rub rubVar = new rub(getContext());
                    rubVar.setScaleType(ImageView.ScaleType.MATRIX);
                    rubVar.setImageBitmap(bitmap);
                    rubVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.y1.getColorFilter();
                    rubVar.n = fi1Var;
                    rubVar.r = colorFilter;
                    rubVar.setRadius(!z ? 0.0f : sqrt);
                    this.K1 = rubVar;
                    rubVar.setOnTouchListener(new e02((byte) 4));
                    this.L1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M1 = ofFloat;
                    ofFloat.addUpdateListener(new me2(this, rubVar, sqrt, z));
                    this.M1.addListener(new lb1((Object) this, (byte) 24));
                    this.M1.setDuration(400L);
                    this.M1.setInterpolator(rt3.e);
                    this.M1.start();
                    frameLayout2.addView(this.K1, new ViewGroup.LayoutParams(-1, -1));
                    hl.d3(new vec((byte) 12, this, z));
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
        sx1 sx1Var2 = rub.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        rub rubVar2 = new rub(getContext());
        rubVar2.setScaleType(ImageView.ScaleType.MATRIX);
        rubVar2.setImageBitmap(bitmap);
        rubVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.y1.getColorFilter();
        rubVar2.n = fi1Var2;
        rubVar2.r = colorFilter2;
        rubVar2.setRadius(!z ? 0.0f : sqrt2);
        this.K1 = rubVar2;
        rubVar2.setOnTouchListener(new e02((byte) 4));
        this.L1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.M1 = ofFloat2;
        ofFloat2.addUpdateListener(new me2(this, rubVar2, sqrt2, z));
        this.M1.addListener(new lb1((Object) this, (byte) 24));
        this.M1.setDuration(400L);
        this.M1.setInterpolator(rt3.e);
        this.M1.start();
        frameLayout2.addView(this.K1, new ViewGroup.LayoutParams(-1, -1));
        hl.d3(new vec((byte) 12, this, z));
    }

    public final void R0(nub nubVar) {
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        cv1 cv1Var = this.u1;
        nubVar.a.a = cv1Var.getResourceProvider();
        nubVar.r1 = new se2(this);
        bg0Var.c = new kc((byte) 24);
        bg0Var.d = new he2(this, (byte) 5);
        bg0Var.b = new he2(this, (byte) 6);
        bg0Var.e = true;
        this.Q1 = nubVar;
        cv1Var.showAsSheet(nubVar, bg0Var);
    }

    @Override // nx0
    public final ArrayList S() {
        le2 le2Var = new le2(this);
        ArrayList arrayList = new ArrayList();
        if (this.u1.w7) {
            e eVar = this.Q1;
            if (eVar instanceof nub) {
                arrayList.addAll(((nub) eVar).T0());
                return arrayList;
            }
        }
        s12 s12Var = this.R1;
        if (s12Var != null) {
            arrayList.addAll(s12Var.S());
        }
        int i = 0;
        arrayList.add(new xsb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, le2Var, xrb.h5));
        int i2 = xrb.Fi;
        View view = this.B1;
        arrayList.add(new xsb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xsb) obj).n = this.r1;
        }
        return arrayList;
    }

    public final void T0(wrb wrbVar) {
        if (wrbVar == null || wrbVar == xrb.I) {
            return;
        }
        this.b2 = true;
        try {
            lq7.e().k(lq7.w4, wrbVar, Boolean.FALSE, null, -1);
        } finally {
            this.b2 = false;
        }
    }

    public final void U0() {
        TextView textView = this.o1;
        if (textView != null) {
            vsb.X(textView, xrb.p5, this.J0);
            int M = hl.M(6.0f);
            int i = xrb.Fi;
            int o = fn2.o(xrb.v0(i, this.J0), 76);
            hf0 i0 = xrb.i0(M, M, M, M, 0, o, o);
            rsb g = vsb.g(i, 76);
            trb trbVar = this.J0;
            textView.setBackground(i0);
            vsb.j(textView, i0, null, g, trbVar);
        }
        TextView textView2 = this.n1;
        if (textView2 != null) {
            int i2 = xrb.p7;
            vsb.X(textView2, i2, this.J0);
            int M2 = hl.M(6.0f);
            int o2 = fn2.o(xrb.v0(i2, this.J0), 76);
            hf0 i02 = xrb.i0(M2, M2, M2, M2, 0, o2, o2);
            rsb g2 = vsb.g(i2, 76);
            trb trbVar2 = this.J0;
            textView2.setBackground(i02);
            vsb.j(textView2, i02, null, g2, trbVar2);
        }
        int i3 = xrb.j5;
        hf0 f0 = xrb.f0(fn2.o(xrb.v0(i3, this.J0), 30), 1, -1);
        rsb g3 = vsb.g(i3, 30);
        trb trbVar3 = this.J0;
        ImageView imageView = this.l1;
        vsb.R(imageView, f0, null, g3, trbVar3);
        int v0 = xrb.v0(i3, this.J0);
        gd0 gd0Var = this.m1;
        gd0Var.a(v0);
        gd0Var.b(xrb.v0(i3, this.J0));
        imageView.invalidate();
        int i4 = xrb.Fi;
        vsb.R(this.z1, xrb.f0(fn2.o(xrb.v0(i4, this.J0), 30), 1, -1), null, vsb.g(i4, 30), this.J0);
        int i5 = xrb.m5;
        trb trbVar4 = this.J0;
        TextView textView3 = this.E1;
        vsb.X(textView3, i5, trbVar4);
        int M3 = hl.M(6.0f);
        int o3 = fn2.o(xrb.v0(i4, this.J0), 76);
        vsb.R(textView3, xrb.i0(M3, M3, M3, M3, 0, o3, o3), null, vsb.g(i4, 76), this.J0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, in] */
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
        qz3 qz3Var;
        cv1 cv1Var = this.u1;
        TLRPC.Chat chat = cv1Var.e;
        byte b = 0;
        if (chat != null && !this.W1 && !this.X1 && this.Y1 == null) {
            this.W1 = true;
            cv1Var.getMessagesController().G0().a(cv1Var.a(), new ie2(this, b));
        }
        boolean z4 = this.O1;
        ul4 ul4Var = this.x1;
        gd0 gd0Var = this.m1;
        TextView textView = this.o1;
        ?? r10 = this.D1;
        TextView textView2 = this.n1;
        TextView textView3 = this.E1;
        View view = this.B1;
        in inVar = this.C1;
        if (!z4) {
            gd0Var.c(z, 1.0f);
            view.setEnabled(false);
            hl.U3(textView3, false, 0.9f, false, z);
            hl.U3(textView2, false, 0.9f, false, z);
            hl.U3(view, false, 1.0f, false, z);
            hl.U3(inVar, false, 0.9f, false, z);
            hl.U3(r10, false, 0.9f, false, z);
            hl.U3(textView, false, 0.9f, false, z);
            hl.U3(ul4Var, true, 1.0f, true, z);
            return;
        }
        hl.U3(ul4Var, false, 1.0f, true, z);
        if (!K0()) {
            gd0Var.c(z, 1.0f);
            view.setEnabled(false);
            hl.U3(textView3, true, 0.9f, false, z);
            hl.U3(textView2, true, 0.9f, false, z);
            hl.U3(view, false, 1.0f, false, z);
            hl.U3(inVar, false, 0.9f, false, z);
            hl.U3(r10, false, 0.9f, false, z);
            hl.U3(textView, false, 0.9f, false, z);
            return;
        }
        gd0Var.c(z, 0.0f);
        view.setEnabled(true);
        xe2 xe2Var = this.F1;
        if (xe2Var == null || (qz3Var = xe2Var.a) == null || !qz3Var.a) {
            inVar.setText(xd6.M0(2131752204, null));
            if (chat != null && (tL_premium_boostsStatus = this.Y1) != null && tL_premium_boostsStatus.level < cv1Var.getMessagesController().l4.o2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                gn2 gn2Var = this.V1;
                if (gn2Var == null) {
                    gn2Var = new gn2(R.drawable.mini_switch_lock, 0);
                    this.V1 = gn2Var;
                    gn2Var.n = 1;
                }
                spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.G(cv1Var.getMessagesController().l4.o2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || inVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.a2;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.a2 = null;
                }
                if (z3) {
                    this.Z1 = z2 ? 1.0f : 0.0f;
                    inVar.setTranslationY((-hl.M(7.0f)) * this.Z1);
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
                hl.U3(textView3, false, 0.9f, false, z);
                hl.U3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                hl.U3(view, z5, 1.0f, false, z);
                hl.U3(inVar, z5, 0.9f, false, z);
                hl.T3(r10, z2, 0.9f, false, 0.7f, z, null);
                hl.U3(textView, z5, 0.9f, false, z);
            }
        } else {
            inVar.setText(xd6.M0(2131752171, null));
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
        hl.U3(textView3, false, 0.9f, false, z);
        hl.U3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        hl.U3(view, z52, 1.0f, false, z);
        hl.U3(inVar, z52, 0.9f, false, z);
        hl.T3(r10, z2, 0.9f, false, 0.7f, z, null);
        hl.U3(textView, z52, 0.9f, false, z);
    }

    @Override // nx0
    public final boolean d0(MotionEvent motionEvent) {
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            lq7.f(this.a).d(new he2(this, (byte) 0));
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        lq7.e().n(this, lq7.l4);
        super.dismiss();
        this.u1.getClass();
        boolean z = this.H1;
        boolean z2 = this.t1;
        rub G0 = (z || this.G1 == z2) ? null : G0();
        if (!this.H1) {
            av1 av1Var = this.r1;
            TLRPC.WallPaper wallPaper = av1Var.g;
            if (wallPaper == null) {
                wallPaper = this.p1;
            }
            av1Var.q(this.s1, wallPaper, G0 == null, Boolean.valueOf(z2), false);
        }
        if (this.G1 != z2) {
            wrb E0 = xrb.I.o() == z2 ? xrb.I : E0(z2);
            if (this.c2) {
                T0(E0);
            } else {
                xrb.t(E0, false, z2);
            }
        }
        this.c2 = false;
        S0(G0);
    }

    @Override // nx0
    public final void e0(float f) {
        oi5 oi5Var = this.N1;
        if (oi5Var != null) {
            oi5Var.a();
        }
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        H0();
    }

    @Override // nx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        kf2 e = kf2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        lq7.e().b(this, lq7.l4);
        this.H1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            L0();
        } else {
            M0(e.d(7));
        }
        if (this.u1.i() == null || qia.a1 <= 0 || this.u1.i().self) {
            return;
        }
        qia.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", qia.a1).apply();
        oi5 oi5Var = new oi5(9, this.u1.getResourceProvider(), getContext(), false);
        this.N1 = oi5Var;
        oi5Var.setVisibility(4);
        this.N1.setShowingDuration(5000L);
        this.N1.setBottomOffset(-hl.M(8.0f));
        boolean z = this.G1;
        oi5 oi5Var2 = this.N1;
        if (z) {
            oi5Var2.setText(hl.T2(xd6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
        } else {
            oi5Var2.setText(hl.T2(xd6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
        }
        hl.e3(new he2(this, b), 1500L);
        this.c.addView(this.N1, rwe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // nx0
    public final void q0() {
        int v0;
        super.q0();
        I0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.G0 != -1 || this.H0 == (v0 = xrb.v0(xrb.i5, this.J0))) {
                return;
            }
            this.H0 = v0;
            hl.p3(this, v0, false, null);
            hl.j3(this, ((double) hl.B(v0)) > 0.721d);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.i5));
    }
}
