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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getUniqueGiftChatThemes;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vg2 extends ry0 implements tw7 {
    public static final /* synthetic */ int b2 = 0;
    public final TextView A1;
    public ug2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public q3c G1;
    public float H1;
    public ValueAnimator I1;
    public jn5 J1;
    public boolean K1;
    public e24 L1;
    public e M1;
    public u22 N1;
    public k9a O1;
    public jo P1;
    public boolean Q1;
    public gp2 R1;
    public boolean S1;
    public boolean T1;
    public TL_stories.TL_premium_boostsStatus U1;
    public float V1;
    public ValueAnimator W1;
    public boolean X1;
    public boolean Y1;
    public int Z1;
    public int a2;
    public final ImageView h1;
    public final pe0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final tg2 m1;
    public final xv1 n1;
    public final e24 o1;
    public final boolean p1;
    public final zv1 q1;
    public final bi9 r1;
    public final cc6 s1;
    public final po4 t1;
    public final cd9 u1;
    public final lj1 v1;
    public final qg2 w1;
    public final View x1;
    public final jo y1;
    public final jo z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg2(zv1 zv1Var, xv1 xv1Var) {
        super(1, (k0c) xv1Var, (Context) zv1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = zv1Var;
        this.n1 = xv1Var;
        this.o1 = xv1Var.f;
        this.l1 = xv1Var.g;
        this.p1 = p0c.I.o();
        tg2 tg2Var = new tg2(this.a, zv1Var.a(), xv1Var, 0);
        this.m1 = tg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = p0c.c5;
            this.F0 = p0c.u0(i, this.H0);
            bm.s3(this, p0c.u0(i, this.H0), false, null);
            bm.m3(this, ((double) bm.B(this.F0)) > 0.721d);
        } else {
            H(p0c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(wi6.M0(2131745235, null));
        xu2.s(textView, p0c.d5, this.H0, 1, 20.0f);
        textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = bm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        pe0 pe0Var = new pe0(false);
        this.i1 = pe0Var;
        imageView.setImageDrawable(pe0Var);
        imageView.setOnClickListener(new gg2(this, b));
        frameLayout.addView(imageView, o6f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, o6f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = p0c.xi;
        int u0 = p0c.u0(i2, this.H0);
        int M2 = bm.M(28.0f);
        cd9 cd9Var = new cd9(R.raw.sun_outline, M2, M2, false, null);
        this.u1 = cd9Var;
        this.C1 = !p0c.I.o();
        K0(p0c.I.o(), false);
        cd9Var.F(true);
        cd9Var.h = true;
        this.Z1 = u0;
        cd9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        lj1 lj1Var = new lj1((byte) 1, getContext(), this);
        this.v1 = lj1Var;
        lj1Var.setAnimation(cd9Var);
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        lj1Var.setOnClickListener(new gg2(this, (byte) 2));
        frameLayout.addView(lj1Var, o6f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new qg2(getContext());
        bi9 bi9Var = new bi9(getContext(), null);
        this.r1 = bi9Var;
        bi9Var.setAdapter(tg2Var);
        bi9Var.setDrawSelection(false);
        bi9Var.setClipChildren(false);
        bi9Var.setClipToPadding(false);
        bi9Var.setHasFixedSize(true);
        bi9Var.setItemAnimator(null);
        bi9Var.setNestedScrollingEnabled(false);
        getContext();
        cc6 cc6Var = new cc6(0, false);
        this.s1 = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        bi9Var.setOnItemClickListener(new u(this, (byte) 12));
        bi9Var.setOnScrollListener(new y(this, (byte) 27));
        po4 po4Var = new po4(getContext(), this.H0);
        this.t1 = po4Var;
        po4Var.setViewType(14);
        po4Var.setVisibility(0);
        frameLayout.addView(po4Var, o6f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(bi9Var, o6f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = bm.M(6.0f);
        int u02 = p0c.u0(i2, this.H0);
        int i3 = p0c.zi;
        int u03 = p0c.u0(i3, this.H0);
        Drawable h0 = p0c.h0(M3, M3, M3, M3, u02, u03, u03);
        n1c M4 = r1c.M(i2);
        n1c M5 = r1c.M(i3);
        k0c k0cVar = this.H0;
        view.setBackground(h0);
        r1c.j(view, h0, M4, M5, k0cVar);
        view.setOnClickListener(new gg2(this, (byte) 3));
        frameLayout.addView(view, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(wi6.M0(2131752094, null));
        } else {
            textView2.setText(wi6.M0(2131752096, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.y1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = p0c.Bi;
        r1c.U(joVar, i4, this.H0);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        frameLayout.addView(joVar, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.z1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        r1c.U(joVar2, i4, this.H0);
        joVar2.setTextSize(bm.M(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(bm.M(11.0f));
        frameLayout.addView(joVar2, o6f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(wi6.M0(2131745674, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new cd1((Object) this, (Object) zv1Var, (byte) 20));
            frameLayout.addView(textView3, o6f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (zv1Var.i() != null) {
                str = moc.k(zv1Var.i(), true);
            } else {
                TLRPC.Chat chat = zv1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(wi6.a0("ChatThemeApplyHint", null, 2131752162, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, o6f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(q3c q3cVar) {
        if (q3cVar == null) {
            return;
        }
        float width = q3cVar.getWidth() / 2.0f;
        float width2 = q3cVar.getWidth();
        float height = q3cVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q3cVar, q3c.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(fw3.e);
        ofFloat.addListener(new l91((Object) q3cVar, (byte) 27));
        ofFloat.start();
    }

    public static o0c z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (p0c.P0(string) != null && !p0c.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (p0c.P0(string2) != null && p0c.P0(string2).o()) {
            str2 = string2;
        }
        return z ? p0c.P0(str2) : p0c.P0(str);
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
    public final void A0(boolean z) {
        long j;
        TLRPC.ChatTheme chatTheme;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z2;
        char c;
        TLRPC.User i;
        boolean z3;
        if (this.S1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.U1;
        byte b = 1;
        zv1 zv1Var = this.q1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < zv1Var.getMessagesController().n4.u2.f()) {
            zv1Var.getMessagesController().G0().b(zv1Var.a(), this.U1, new fg2(this, b));
            return;
        }
        e24 e24Var = this.B1.a;
        b41 b41Var = null;
        if (e24Var != this.L1) {
            TLRPC.ChatTheme chatTheme2 = !e24Var.a ? e24Var.d : null;
            if (e24Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) hh2.e(e24Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) e24Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = e24Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                dk.k0(getContext(), this.H0, this.a, tL_starGiftUnique, j, new eg2(this, b));
                                return;
                            }
                            hh2.e(this.a).a(zv1Var.a(), false, false);
                            hh2.e(this.a).q(zv1Var.a(), w1c.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = F0() ? null : this.n1.g;
                            boolean z4 = this.C1;
                            boolean z5 = this.p1;
                            q3c B0 = z4 != z5 ? B0() : null;
                            z2 = e24Var.a;
                            xv1 xv1Var = this.n1;
                            if (z2) {
                                c = 0;
                                xv1Var.q(null, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                xv1Var.q(e24Var, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                            }
                            N0(B0);
                            this.D1 = true;
                            i = zv1Var.i();
                            if (i != null && !i.self) {
                                z3 = e24Var.a;
                                hfb hfbVar = new hfb(getContext(), null, 1, -1, e24Var.e(), zv1Var.getResourceProvider());
                                hfbVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = hfbVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    nu9.r("ThemeAlsoAppliedForHint", null, 2131743666, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    nu9.r("ThemeAlsoDisabledForHint", null, 2131743665, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                b41Var = b41.g(zv1Var, hfbVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    hh2.e(this.a).a(zv1Var.a(), false, false);
                    hh2.e(this.a).q(zv1Var.a(), w1c.c(chatTheme2), chatTheme2, true);
                    if (F0()) {
                    }
                    boolean z42 = this.C1;
                    boolean z52 = this.p1;
                    if (z42 != z52) {
                    }
                    z2 = e24Var.a;
                    xv1 xv1Var2 = this.n1;
                    if (z2) {
                    }
                    N0(B0);
                    this.D1 = true;
                    i = zv1Var.i();
                    if (i != null) {
                        z3 = e24Var.a;
                        hfb hfbVar2 = new hfb(getContext(), null, 1, -1, e24Var.e(), zv1Var.getResourceProvider());
                        hfbVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = hfbVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        b41Var = b41.g(zv1Var, hfbVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = e24Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            hh2.e(this.a).a(zv1Var.a(), false, false);
            hh2.e(this.a).q(zv1Var.a(), w1c.c(chatTheme2), chatTheme2, true);
            if (F0()) {
            }
            boolean z422 = this.C1;
            boolean z522 = this.p1;
            if (z422 != z522) {
            }
            z2 = e24Var.a;
            xv1 xv1Var22 = this.n1;
            if (z2) {
            }
            N0(B0);
            this.D1 = true;
            i = zv1Var.i();
            if (i != null) {
            }
        }
        dismiss();
        if (b41Var != null) {
            b41Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q3c B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        zv1 zv1Var = this.q1;
        Activity parentActivity = zv1Var != null ? zv1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? bm.C0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = bm.L3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    zf4.g(th, true);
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
        q3c q3cVar = new q3c(parentActivity);
        q3cVar.setScaleType(ImageView.ScaleType.MATRIX);
        q3cVar.setImageBitmap(bitmap2);
        q3cVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        q3cVar.setRadius(0.0f);
        frameLayout.addView(q3cVar, new FrameLayout.LayoutParams(-1, -1));
        return q3cVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = wi6.M0(2131752152, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752153, null);
        alertDialog$Builder.j(wi6.M0(2131752155, null), new vd(this) { // from class: hg2
            public final /* synthetic */ vg2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void u(de deVar2, int i) {
                byte b3 = b;
                vg2 vg2Var = this.b;
                switch (b3) {
                    case 0:
                        vg2Var.A0(false);
                        break;
                    default:
                        vg2Var.dismiss();
                        break;
                }
            }
        });
        final byte b3 = 1;
        alertDialog$Builder.g(wi6.M0(2131752154, null), new vd(this) { // from class: hg2
            public final /* synthetic */ vg2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void u(de deVar2, int i) {
                byte b32 = b3;
                vg2 vg2Var = this.b;
                switch (b32) {
                    case 0:
                        vg2Var.A0(false);
                        break;
                    default:
                        vg2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = p0c.u0(p0c.xi, this.H0);
            cd9 cd9Var = this.u1;
            if (cd9Var != null && u0 != this.Z1) {
                this.Z1 = u0;
                cd9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            pe0 pe0Var = this.i1;
            if (pe0Var != null) {
                int i = p0c.d5;
                pe0Var.a(p0c.u0(i, this.H0));
                pe0Var.b(p0c.u0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = p0c.u0(p0c.b5, this.H0);
            if (u02 != this.a2) {
                this.a2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void E0() {
        if (this.I || this.D1) {
            return;
        }
        p0c.b = false;
        TLRPC.WallPaper wallPaper = F0() ? null : this.n1.g;
        e24 e24Var = this.B1.a;
        boolean z = e24Var.a;
        boolean z2 = this.C1;
        xv1 xv1Var = this.n1;
        if (z) {
            xv1Var.q(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            xv1Var.q(e24Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        u22 u22Var = this.N1;
        if (u22Var != null) {
            t32 t32Var = u22Var.x1;
            if (t32Var != null) {
                boolean z3 = this.C1;
                qz0 qz0Var = t32Var.M;
                ((ArrayList) qz0Var.e).clear();
                WallpapersListActivity.B0((ArrayList) qz0Var.e, z3);
                qz0Var.f();
            }
            this.N1.N();
        }
        tg2 tg2Var = this.m1;
        if (tg2Var == null || tg2Var.d == null) {
            return;
        }
        for (int i = 0; i < tg2Var.d.size(); i++) {
            ((ug2) tg2Var.d.get(i)).c = this.C1 ? 1 : 0;
        }
        tg2Var.f();
    }

    public final boolean F0() {
        if (this.B1 == null) {
            return false;
        }
        e24 e24Var = this.L1;
        w1c w1cVar = e24Var != null ? e24Var.c : null;
        if (w1cVar == null) {
            w1cVar = w1c.d("❌");
        }
        e24 e24Var2 = this.B1.a;
        w1c w1cVar2 = e24Var2 != null ? e24Var2.c : null;
        if (w1cVar2 == null) {
            w1cVar2 = w1c.d("❌");
        }
        return !w1c.a(w1cVar, w1cVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.Q1) {
            return;
        }
        hh2 e = hh2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.Q1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new rg2(this, e), false);
                return;
            }
            sg2 sg2Var = new sg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            gh2 gh2Var = e.f;
            boolean z = currentTimeMillis - gh2Var.b > 7200000;
            if (((ArrayList) gh2Var.d) == null || !gh2Var.c || z) {
                TLMethod_account_getUniqueGiftChatThemes tLMethod_account_getUniqueGiftChatThemes = new TLMethod_account_getUniqueGiftChatThemes();
                gh2 gh2Var2 = e.f;
                tLMethod_account_getUniqueGiftChatThemes.offset = (String) gh2Var2.e;
                tLMethod_account_getUniqueGiftChatThemes.hash = gh2Var2.a;
                tLMethod_account_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                wr3 wr3Var = hh2.s;
                Objects.requireNonNull(wr3Var);
                connectionsManager.sendRequestTyped(tLMethod_account_getUniqueGiftChatThemes, new wg2(wr3Var, b), new xg2(e, sg2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ug2 ug2Var = new ug2((e24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            e24 e24Var = this.n1.f;
            this.L1 = e24Var;
            if (e24Var != null) {
                e24Var.k();
            }
        }
        arrayList2.add(0, ug2Var);
        if (!this.K1) {
            this.B1 = ug2Var;
        }
        e24 e24Var2 = this.L1;
        w1c w1cVar = e24Var2 != null ? e24Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            e24 e24Var3 = (e24) arrayList.get(i);
            ug2 ug2Var2 = new ug2(e24Var3);
            e24Var3.m(this.a);
            ug2Var2.c = this.C1 ? 1 : 0;
            if (w1c.a(e24Var3.c, w1cVar)) {
                arrayList2.add(1, ug2Var2);
                z = true;
            } else {
                arrayList2.add(ug2Var2);
            }
            i++;
            z = z;
        }
        e24 e24Var4 = this.L1;
        if (e24Var4 != null && !z) {
            ug2 ug2Var3 = new ug2(e24Var4);
            e24Var4.m(this.a);
            ug2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, ug2Var3);
        }
        tg2 tg2Var = this.m1;
        tg2Var.d = arrayList2;
        tg2Var.f();
        this.v1.setVisibility(0);
        if (!this.K1) {
            J0(false);
            this.r1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.K1 = true;
        Q0(true);
    }

    public final void I0() {
        if (this.I || this.D1) {
            return;
        }
        this.E1 = false;
        this.q1.getClass();
        TLRPC.WallPaper wallPaper = F0() ? null : this.l1;
        e24 e24Var = this.B1.a;
        boolean z = e24Var.a;
        boolean z2 = this.C1;
        xv1 xv1Var = this.n1;
        if (z) {
            xv1Var.q(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            xv1Var.q(e24Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        tg2 tg2Var = this.m1;
        ArrayList arrayList = tg2Var.d;
        e24 e24Var = this.L1;
        cc6 cc6Var = this.s1;
        bi9 bi9Var = this.r1;
        if (e24Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (w1c.a(((ug2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (ug2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.F1 = i;
                tg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, tg2Var.d.size() - 1);
                if (z) {
                    bi9Var.E0(min);
                } else {
                    cc6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ug2) arrayList.get(0);
            tg2Var.E(0);
            if (z) {
                bi9Var.E0(0);
            } else {
                cc6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.C1 != z) {
            this.C1 = z;
            lj1 lj1Var = this.v1;
            cd9 cd9Var = this.u1;
            if (z2) {
                cd9Var.L(z ? cd9Var.e[0] : 0);
                if (lj1Var != null) {
                    lj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? cd9Var.e[0] - 1 : 0;
            cd9Var.J(i, false, true);
            cd9Var.L(i);
            if (lj1Var != null) {
                lj1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(boolean z) {
        char c;
        Bitmap bitmap;
        if (this.I || this.X1) {
            return;
        }
        ValueAnimator valueAnimator = this.I1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zv1 zv1Var = this.q1;
        FrameLayout frameLayout = (FrameLayout) zv1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = zv1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap C0 = bm.C0(window);
            Bitmap C02 = C0 != null ? bm.C0(window2) : null;
            if (C0 != null) {
                if (C02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    c = 0;
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(C0, r6[0] - r13[0], r6[1] - r13[1], (Paint) null);
                    canvas.drawBitmap(C02, 0.0f, 0.0f, (Paint) null);
                    C0.recycle();
                    C02.recycle();
                    lj1 lj1Var = this.v1;
                    if (bitmap == null) {
                        q3c.a(bitmap, null, lj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        lj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        lj1Var.setAlpha(1.0f);
                    }
                    lj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (lj1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (lj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    qy1 qy1Var = q3c.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    q3c q3cVar = new q3c(getContext());
                    q3cVar.setScaleType(ImageView.ScaleType.MATRIX);
                    q3cVar.setImageBitmap(bitmap);
                    q3cVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.u1.getColorFilter();
                    q3cVar.n = lj1Var;
                    q3cVar.r = colorFilter;
                    q3cVar.setRadius(!z ? 0.0f : sqrt);
                    this.G1 = q3cVar;
                    q3cVar.setOnTouchListener(new s52((byte) 2));
                    this.H1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I1 = ofFloat;
                    ofFloat.addUpdateListener(new jg2(this, q3cVar, sqrt, z));
                    this.I1.addListener(new l91(this, b));
                    this.I1.setDuration(400L);
                    this.I1.setInterpolator(fw3.e);
                    this.I1.start();
                    frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
                    bm.g3(new ync((byte) 12, this, z));
                }
                C0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        lj1 lj1Var2 = this.v1;
        if (bitmap == null) {
        }
        lj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (lj1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (lj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        qy1 qy1Var2 = q3c.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        q3c q3cVar2 = new q3c(getContext());
        q3cVar2.setScaleType(ImageView.ScaleType.MATRIX);
        q3cVar2.setImageBitmap(bitmap);
        q3cVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.u1.getColorFilter();
        q3cVar2.n = lj1Var2;
        q3cVar2.r = colorFilter2;
        q3cVar2.setRadius(!z ? 0.0f : sqrt2);
        this.G1 = q3cVar2;
        q3cVar2.setOnTouchListener(new s52((byte) 2));
        this.H1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I1 = ofFloat2;
        ofFloat2.addUpdateListener(new jg2(this, q3cVar2, sqrt2, z));
        this.I1.addListener(new l91(this, b));
        this.I1.setDuration(400L);
        this.I1.setInterpolator(fw3.e);
        this.I1.start();
        frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
        bm.g3(new ync((byte) 12, this, z));
    }

    public final void M0(k3c k3cVar) {
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        zv1 zv1Var = this.q1;
        k3cVar.a.a = zv1Var.getResourceProvider();
        k3cVar.r1 = new pg2(this);
        kh0Var.c = new vc((byte) 24);
        kh0Var.d = new eg2(this, (byte) 5);
        kh0Var.b = new eg2(this, (byte) 6);
        kh0Var.e = true;
        this.M1 = k3cVar;
        zv1Var.showAsSheet(k3cVar, kh0Var);
    }

    public final void O0(o0c o0cVar) {
        if (o0cVar == null || o0cVar == p0c.I) {
            return;
        }
        this.X1 = true;
        try {
            xw7.e().k(xw7.B4, o0cVar, Boolean.FALSE, null, -1);
        } finally {
            this.X1 = false;
        }
    }

    @Override // ry0
    public final ArrayList P() {
        ig2 ig2Var = new ig2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.x7) {
            e eVar = this.M1;
            if (eVar instanceof k3c) {
                arrayList.addAll(((k3c) eVar).V0());
                return arrayList;
            }
        }
        u22 u22Var = this.N1;
        if (u22Var != null) {
            arrayList.addAll(u22Var.h());
        }
        int i = 0;
        arrayList.add(new t1c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ig2Var, p0c.b5));
        int i2 = p0c.xi;
        View view = this.x1;
        arrayList.add(new t1c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t1c) obj).n = this.n1;
        }
        return arrayList;
    }

    public final void P0() {
        TextView textView = this.k1;
        if (textView != null) {
            r1c.X(textView, p0c.j5, this.H0);
            int M = bm.M(6.0f);
            int i = p0c.xi;
            int p = fp2.p(p0c.u0(i, this.H0), 76);
            tx9 h0 = p0c.h0(M, M, M, M, 0, p, p);
            n1c g = r1c.g(i, 76);
            k0c k0cVar = this.H0;
            textView.setBackground(h0);
            r1c.j(textView, h0, null, g, k0cVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = p0c.j7;
            r1c.X(textView2, i2, this.H0);
            int M2 = bm.M(6.0f);
            int p2 = fp2.p(p0c.u0(i2, this.H0), 76);
            tx9 h02 = p0c.h0(M2, M2, M2, M2, 0, p2, p2);
            n1c g2 = r1c.g(i2, 76);
            k0c k0cVar2 = this.H0;
            textView2.setBackground(h02);
            r1c.j(textView2, h02, null, g2, k0cVar2);
        }
        int i3 = p0c.d5;
        tx9 d0 = p0c.d0(fp2.p(p0c.u0(i3, this.H0), 30), 1, -1);
        n1c g3 = r1c.g(i3, 30);
        k0c k0cVar3 = this.H0;
        ImageView imageView = this.h1;
        r1c.R(imageView, d0, null, g3, k0cVar3);
        int u0 = p0c.u0(i3, this.H0);
        pe0 pe0Var = this.i1;
        pe0Var.a(u0);
        pe0Var.b(p0c.u0(i3, this.H0));
        imageView.invalidate();
        int i4 = p0c.xi;
        r1c.R(this.v1, p0c.d0(fp2.p(p0c.u0(i4, this.H0), 30), 1, -1), null, r1c.g(i4, 30), this.H0);
        int i5 = p0c.g5;
        k0c k0cVar4 = this.H0;
        TextView textView3 = this.A1;
        r1c.X(textView3, i5, k0cVar4);
        int M3 = bm.M(6.0f);
        int p3 = fp2.p(p0c.u0(i4, this.H0), 76);
        r1c.R(textView3, p0c.h0(M3, M3, M3, M3, 0, p3, p3), null, r1c.g(i4, 76), this.H0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, jo] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        e24 e24Var;
        zv1 zv1Var = this.q1;
        TLRPC.Chat chat = zv1Var.e;
        byte b = 0;
        if (chat != null && !this.S1 && !this.T1 && this.U1 == null) {
            this.S1 = true;
            zv1Var.getMessagesController().G0().a(zv1Var.a(), new fg2(this, b));
        }
        boolean z4 = this.K1;
        po4 po4Var = this.t1;
        pe0 pe0Var = this.i1;
        TextView textView = this.k1;
        ?? r10 = this.z1;
        TextView textView2 = this.j1;
        TextView textView3 = this.A1;
        View view = this.x1;
        jo joVar = this.y1;
        if (!z4) {
            pe0Var.c(z, 1.0f);
            view.setEnabled(false);
            bm.X3(textView3, false, 0.9f, false, z);
            bm.X3(textView2, false, 0.9f, false, z);
            bm.X3(view, false, 1.0f, false, z);
            bm.X3(joVar, false, 0.9f, false, z);
            bm.X3(r10, false, 0.9f, false, z);
            bm.X3(textView, false, 0.9f, false, z);
            bm.X3(po4Var, true, 1.0f, true, z);
            return;
        }
        bm.X3(po4Var, false, 1.0f, true, z);
        if (!F0()) {
            pe0Var.c(z, 1.0f);
            view.setEnabled(false);
            bm.X3(textView3, true, 0.9f, false, z);
            bm.X3(textView2, true, 0.9f, false, z);
            bm.X3(view, false, 1.0f, false, z);
            bm.X3(joVar, false, 0.9f, false, z);
            bm.X3(r10, false, 0.9f, false, z);
            bm.X3(textView, false, 0.9f, false, z);
            return;
        }
        pe0Var.c(z, 0.0f);
        view.setEnabled(true);
        ug2 ug2Var = this.B1;
        if (ug2Var == null || (e24Var = ug2Var.a) == null || !e24Var.a) {
            joVar.setText(wi6.M0(2131752203, null));
            if (chat != null && (tL_premium_boostsStatus = this.U1) != null && tL_premium_boostsStatus.level < zv1Var.getMessagesController().n4.u2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                gp2 gp2Var = this.R1;
                if (gp2Var == null) {
                    gp2Var = new gp2(R.drawable.mini_switch_lock, 0);
                    this.R1 = gp2Var;
                    gp2Var.n = 1;
                }
                spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.G(zv1Var.getMessagesController().n4.u2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || joVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.W1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.W1 = null;
                }
                if (z3) {
                    this.V1 = z2 ? 1.0f : 0.0f;
                    joVar.setTranslationY((-bm.M(7.0f)) * this.V1);
                } else {
                    float f = this.V1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.W1 = ofFloat;
                    ofFloat.addUpdateListener(new a02(this, (byte) 12));
                    this.W1.addListener(new a8((byte) 19, (Object) this, z2));
                    this.W1.start();
                }
                bm.X3(textView3, false, 0.9f, false, z);
                bm.X3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                bm.X3(view, z5, 1.0f, false, z);
                bm.X3(joVar, z5, 0.9f, false, z);
                bm.W3(r10, z2, 0.9f, false, 0.7f, z, null);
                bm.X3(textView, z5, 0.9f, false, z);
            }
        } else {
            joVar.setText(wi6.M0(2131752170, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.W1;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        bm.X3(textView3, false, 0.9f, false, z);
        bm.X3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        bm.X3(view, z52, 1.0f, false, z);
        bm.X3(joVar, z52, 0.9f, false, z);
        bm.W3(r10, z2, 0.9f, false, 0.7f, z, null);
        bm.X3(textView, z52, 0.9f, false, z);
    }

    @Override // ry0
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent == null || !F0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.q1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // ry0
    public final void a0(float f) {
        jn5 jn5Var = this.J1;
        if (jn5Var != null) {
            jn5Var.a();
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            xw7.f(this.a).d(new eg2(this, (byte) 0));
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        xw7.e().n(this, xw7.q4);
        super.dismiss();
        this.q1.getClass();
        boolean z = this.D1;
        boolean z2 = this.p1;
        q3c B0 = (z || this.C1 == z2) ? null : B0();
        if (!this.D1) {
            xv1 xv1Var = this.n1;
            TLRPC.WallPaper wallPaper = xv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            xv1Var.q(this.o1, wallPaper, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.C1 != z2) {
            o0c z0 = p0c.I.o() == z2 ? p0c.I : z0(z2);
            if (this.Y1) {
                O0(z0);
            } else {
                p0c.q(z0, false, z2);
            }
        }
        this.Y1 = false;
        N0(B0);
    }

    @Override // ry0
    public final void l0() {
        int u0;
        super.l0();
        D0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.E0 != -1 || this.F0 == (u0 = p0c.u0(p0c.c5, this.H0))) {
                return;
            }
            this.F0 = u0;
            bm.s3(this, u0, false, null);
            bm.m3(this, ((double) bm.B(u0)) > 0.721d);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        C0();
    }

    @Override // ry0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        hh2 e = hh2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        xw7.e().b(this, xw7.q4);
        this.D1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.q1.i() == null || hqa.b1 <= 0 || this.q1.i().self) {
            return;
        }
        hqa.b1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", hqa.b1).apply();
        jn5 jn5Var = new jn5(9, this.q1.getResourceProvider(), getContext(), false);
        this.J1 = jn5Var;
        jn5Var.setVisibility(4);
        this.J1.setShowingDuration(5000L);
        this.J1.setBottomOffset(-bm.M(8.0f));
        boolean z = this.C1;
        jn5 jn5Var2 = this.J1;
        if (z) {
            jn5Var2.setText(bm.W2(wi6.a0("ChatThemeDaySwitchTooltip", null, 2131752159, new Object[0])));
        } else {
            jn5Var2.setText(bm.W2(wi6.a0("ChatThemeNightSwitchTooltip", null, 2131752156, new Object[0])));
        }
        bm.h3(new eg2(this, b), 1500L);
        this.c.addView(this.J1, o6f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // ry0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.c5));
    }
}
